#!/usr/bin/env python3
"""Unified V2 LTCT course runner. All grading uses the Java CLI and Docker."""
import argparse, collections, csv, datetime, hashlib, json, os, re, subprocess, sys, zipfile
from pathlib import Path
ROOT = Path(__file__).resolve().parents[1]
MANIFEST = ROOT / 'courses/ltct/manifest.json'

def read_json(path):
    return json.loads(path.read_text(encoding='utf-8-sig'))

def resolve(relative):
    p = (ROOT / relative).resolve()
    if not p.is_relative_to(ROOT):
        raise ValueError('Path escapes project: ' + relative)
    return p

def sha(path):
    return hashlib.sha256(path.read_bytes()).hexdigest()

def load_course():
    m = read_json(MANIFEST)
    if m['schemaVersion'] != 2:
        raise ValueError('Expected course manifest schemaVersion 2')
    entries = m['entries']
    if len({e['id'] for e in entries}) != len(entries):
        raise ValueError('Duplicate case ID')
    if len({e['submission'] for e in entries}) != len(entries):
        raise ValueError('Duplicate submission path')
    return m

def check(m):
    ids = sorted({e['problem'] for e in m['entries']})
    tests = 0
    for ident in ids:
        if not re.fullmatch(r'[A-Z][A-Z0-9_]{0,63}', ident):
            raise ValueError('Invalid problem ID: ' + ident)
        p = read_json(resolve(m['problemDirectory']) / (ident + '.json'))
        suite = p['suite']['tests']
        if p['id'] != ident or len({t['id'] for t in suite}) != len(suite):
            raise ValueError('Problem/test IDs differ: ' + ident)
        digest = hashlib.sha256(json.dumps(suite, sort_keys=True, ensure_ascii=False, separators=(',', ':')).encode()).hexdigest()
        if digest != p['suite']['approvalHash'] or not p['suite']['approvedBy'].strip():
            raise ValueError('Suite approval invalid: ' + ident)
        tests += len(suite)
        for i, t in enumerate(suite, 1):
            for ext, field in [('in', 'input'), ('out', 'expected')]:
                path = resolve(m['testcaseDirectory']) / ident / f'{i:02}.{ext}'
                # Compare bytes so CRLF conversion of significant outputs is caught.
                if path.read_bytes() != t[field].encode('utf-8'):
                    raise ValueError('Exported testcase differs: ' + str(path.relative_to(ROOT)))
    for e in m['entries']:
        zp = resolve(e['submission'])
        with zipfile.ZipFile(zp) as z:
            if z.testzip() is not None:
                raise ValueError('ZIP CRC failure: ' + e['submission'])
            names = z.namelist()
            if len(set(names)) != len(names):
                raise ValueError('Duplicate ZIP entry: ' + e['id'])
            source = ROOT / 'submission_sources/ltct' / e['problem'] / zp.stem
            for name in names:
                file = (source / name).resolve()
                if not file.is_relative_to(source.resolve()) or z.read(name) != file.read_bytes():
                    raise ValueError('ZIP/source differs: ' + e['id'])
    checksum_path = ROOT / 'courses/ltct/checksums.json'
    if checksum_path.is_file():
        for name, expected in read_json(checksum_path).items():
            if sha(resolve(name)) != expected:
                raise ValueError('Data checksum differs: ' + name)
    counts = dict(collections.Counter(e['variant'] for e in m['entries']))
    print(json.dumps(dict(status='PASS', problems=len(ids), testcases=tests, submissions=len(m['entries']), variants=counts), ensure_ascii=False))

def find_jar(value):
    if value:
        p = value.resolve()
    else:
        p = next((p for p in [ROOT/'target/autograder-x-cli.jar', ROOT/'dist/autograder-x-cli.jar'] if p.is_file()), None)
    if p is None or not p.is_file():
        raise ValueError('JAR not found. Build with mvn -B -ntp clean verify, or pass --jar.')
    return p

def cli_main(a, m):
    variants = {s.strip().upper() for s in a.variants.split(',')}
    if variants == {'ALL'}:
        variants = {'AC', 'WA', 'CE', 'PARTIAL'}
    if not variants or variants - {'AC', 'WA', 'CE', 'PARTIAL'}:
        raise ValueError('--variants accepts all or AC,WA,CE,PARTIAL')
    entries = [e for e in m['entries'] if e['variant'] in variants and (not a.only or any(e['problem'].startswith(x) or e['id'].startswith(x) for x in a.only))]
    if not entries:
        raise ValueError('No matching submissions')
    jar = find_jar(a.jar)
    image = a.image or os.environ.get('AUTOGRADER_SANDBOX_IMAGE')
    imagefile = ROOT / 'workspace/sandbox-image.txt'
    if not image and imagefile.is_file():
        image = imagefile.read_text(encoding='utf-8-sig').strip()
    base = ['java', '-jar', str(jar)]
    if image:
        base += ['--image', image]
    output = (a.results or ROOT/'workspace/course-results'/datetime.datetime.now().strftime('%Y%m%d-%H%M%S-%f')).resolve()
    output.mkdir(parents=True, exist_ok=False)
    (output/'logs').mkdir()
    (output/'runs').mkdir()
    rows = []
    def call(label, args):
        try:
            r = subprocess.run(base + args, cwd=ROOT, capture_output=True, timeout=1800)
            stdout, stderr, code = r.stdout, r.stderr, r.returncode
        except (OSError, subprocess.TimeoutExpired) as ex:
            stdout, stderr, code = b'', str(ex).encode('utf-8'), 3
        (output/'logs'/f'{label}.stdout.json').write_bytes(stdout)
        (output/'logs'/f'{label}.stderr.txt').write_bytes(stderr)
        try:
            value = json.loads(stdout.decode('utf-8-sig'))
        except (ValueError, UnicodeError):
            value = {}
        return code, value, stdout.decode('utf-8', errors='replace'), stderr.decode('utf-8', errors='replace')
    fields = ['problem', 'caseId', 'variant', 'status', 'expected', 'actual', 'expectedScore', 'score', 'acceptedTests', 'totalTests', 'exit', 'reason', 'run']
    def save():
        summary = dict(projectVersion='2.0.0', mode=a.action, selectedSubmissions=len(entries), results=rows,
                       passed=sum(r['status']=='PASS' for r in rows), failed=sum(r['status']=='FAIL' for r in rows), blocked=sum(r['status']=='BLOCKED' for r in rows))
        (output/'summary.json').write_text(json.dumps(summary, ensure_ascii=False, indent=2)+'\n', encoding='utf-8')
        with (output/'summary.csv').open('w', encoding='utf-8-sig', newline='') as f:
            writer = csv.DictWriter(f, fieldnames=fields, extrasaction='ignore')
            writer.writeheader()
            writer.writerows(rows)
    formats = ['json','yaml'] if a.problem_format == 'both' else [a.problem_format]
    for ident in sorted({e['problem'] for e in entries}):
        for ext in formats:
            code, value, _, error = call(ident+'-validate-'+ext, ['problem','validate',str(resolve(m['problemDirectory'])/(ident+'.'+ext))])
            ok = code==0 and value.get('status')=='PASS' and value.get('approval')=='APPROVED'
            rows.append(dict(problem=ident, caseId='VALIDATE-'+ext, variant='VALIDATE', status='PASS' if ok else 'FAIL', exit=code, reason='' if ok else error or 'Require status PASS and approval APPROVED'))
            print(f'VALIDATE {ident}.{ext}: {rows[-1]["status"]}', flush=True)
    save()
    if any(r['status']=='FAIL' for r in rows):
        print('Validation failed. Results:', output)
        return 1
    if a.action == 'validate':
        print('Results:', output)
        return 0
    if a.problem_format == 'both':
        raise ValueError('Use --problem-format json or yaml for grade; both is for validate only')
    code, doctor, out, err = call('doctor', ['doctor'])
    if code or doctor.get('status') != 'PASS':
        reason = doctor.get('reason') or err.strip() or 'Doctor returned invalid output'
        rows.extend(dict(problem=e['problem'], caseId=e['id'], variant=e['variant'], status='BLOCKED', expected=e['expectedAssessment'], expectedScore=e['expectedScore'], exit=code, reason=reason) for e in entries)
        save()
        print('BLOCKED:', reason)
        print(out, err)
        print('Results:', output)
        return 3
    for e in entries:
        run = output/'runs'/e['id']
        code, value, _, error = call(e['id'], ['grade','run','--submission',str(resolve(e['submission'])),'--problem',str(resolve(m['problemDirectory'])/(e['problem']+'.'+a.problem_format)),'--output',str(run)])
        report = run/'report.json'
        if report.is_file():
            try:
                value = read_json(report)
            except (ValueError, OSError):
                value = {}
        actual = value.get('assessmentStatus')
        score = (value.get('score') or {}).get('total')
        tests = value.get('tests', [])
        accepted = sum(t.get('assessmentStatus')=='ACCEPTED' for t in tests)
        if code==3 or actual=='NOT_GRADED':
            status, reason = 'BLOCKED', '; '.join(str(x) for x in value.get('limitations',[])) or error or 'Pipeline did not grade'
        else:
            ok = code==0 and actual==e['expectedAssessment'] and isinstance(score,(int,float)) and abs(score-e['expectedScore'])<1e-6
            ok = ok and accepted==e['expectedAcceptedTests'] and len(tests)==e['expectedTotalTests']
            verified, evidence, _, _ = call(e['id']+'-verify', ['evidence','verify','--run',str(run)]) if report.is_file() else (5,{},'', '')
            ok = ok and verified==0 and evidence.get('status')=='PASS'
            status = 'PASS' if ok else 'FAIL'
            reason = '' if ok else error or 'Verdict/score/test count/evidence differs from expected'
        rows.append(dict(problem=e['problem'], caseId=e['id'], variant=e['variant'], status=status, expected=e['expectedAssessment'], actual=actual, expectedScore=e['expectedScore'], score=score, acceptedTests=accepted, totalTests=len(tests), exit=code, reason=reason, run=str(run)))
        save()
        print(f'{e["id"]}: {status}; verdict={actual}; accepted={accepted}/{len(tests)}; score={score}', flush=True)
    print('Results:', output)
    return 1 if any(r['status']=='FAIL' for r in rows) else 3 if any(r['status']=='BLOCKED' for r in rows) else 0

def main():
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('action', choices=['check','list','validate','grade'])
    p.add_argument('--jar', type=Path)
    p.add_argument('--image')
    p.add_argument('--variants', default='all')
    p.add_argument('--only', nargs='+', help='Problem/case IDs or prefixes')
    p.add_argument('--problem-format', choices=['json','yaml','both'], default='json')
    p.add_argument('--results', type=Path)
    a = p.parse_args()
    if a.action=='grade' and a.problem_format=='both':
        p.error('--problem-format both is only supported for validate')
    m = load_course()
    if a.action=='check':
        check(m)
        return 0
    if a.action=='list':
        for e in m['entries']:
            if not a.only or any(e['problem'].startswith(x) or e['id'].startswith(x) for x in a.only):
                print(f'{e["id"]}\t{e["variant"]}\t{e["expectedScore"]}\t{e["submission"]}')
        return 0
    return cli_main(a, m)

if __name__ == '__main__':
    try:
        sys.exit(main())
    except (ValueError, OSError, KeyError, zipfile.BadZipFile) as ex:
        print('ERROR:', str(ex), file=sys.stderr)
        sys.exit(2)
