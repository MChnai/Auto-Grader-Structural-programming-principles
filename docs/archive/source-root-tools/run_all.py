#!/usr/bin/env python3
"""Only invoke the AutoGrader JAR; never compile or run submissions on the host."""
import argparse,csv,datetime,json,os,subprocess,sys
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
def main():
 p=argparse.ArgumentParser(description=__doc__)
 p.add_argument('--jar',required=True,type=Path);p.add_argument('--mode',choices=['validate','grade'],default='grade')
 p.add_argument('--variants',default='AC',help='AC or AC,WA,CE');p.add_argument('--only',nargs='+',help='Problem IDs or prefixes, e.g. T01 T07_REVERSE')
 p.add_argument('--problem-format',choices=['json','yaml'],default='json');p.add_argument('--image');p.add_argument('--results',type=Path)
 a=p.parse_args();jar=a.jar.resolve()
 if not jar.is_file():p.error('JAR does not exist: '+str(jar))
 variants={x.strip().upper()for x in a.variants.split(',')}
 if not variants or variants-{'AC','WA','CE'}:p.error('--variants must contain AC,WA,CE')
 entries=json.loads((ROOT/'manifest.json').read_text(encoding='utf-8'))['entries']
 entries=[e for e in entries if e['variant']in variants and(not a.only or any(e['problem'].startswith(v)for v in a.only))]
 if not entries:p.error('No matching submissions')
 ids=sorted({e['problem']for e in entries})
 result=(a.results or ROOT/'results'/datetime.datetime.now().strftime('%Y%m%d-%H%M%S-%f')).resolve()
 result.mkdir(parents=True,exist_ok=False);(result/'logs').mkdir();(result/'runs').mkdir()
 base=['java','-jar',str(jar)]
 image=a.image or os.environ.get('AUTOGRADER_SANDBOX_IMAGE')
 if image:base+=['--image',image]
 def cli(label,args):
  # No shell, so spaces/non-ASCII in paths are passed as single arguments.
  try:
   r=subprocess.run(base+args,cwd=ROOT,capture_output=True,timeout=3600)
   (result/'logs'/f'{label}.stdout.json').write_bytes(r.stdout);(result/'logs'/f'{label}.stderr.txt').write_bytes(r.stderr)
   try:obj=json.loads(r.stdout.decode('utf-8-sig'))
   except (ValueError,UnicodeError):obj={}
   return r.returncode,obj
  except (OSError,subprocess.TimeoutExpired)as ex:
   (result/'logs'/f'{label}.stderr.txt').write_text(str(ex),encoding='utf-8');return 3,{}
 rows=[]
 def save():
  summary=dict(mode=a.mode,results=rows,passed=sum(r['status']=='PASS'for r in rows),failed=sum(r['status']=='FAIL'for r in rows),blocked=sum(r['status']=='BLOCKED'for r in rows))
  (result/'summary.json').write_text(json.dumps(summary,ensure_ascii=False,indent=2),encoding='utf-8')
  with (result/'summary.csv').open('w',encoding='utf-8-sig',newline='')as f:
   fields=['problem','variant','status','expected','actual','score','exit','reason','run'];w=csv.DictWriter(f,fieldnames=fields,extrasaction='ignore');w.writeheader();w.writerows(rows)
 for id in ids:
  rc,v=cli(id+'-validate',['problem','validate',str(ROOT/'problems'/f'{id}.{a.problem_format}')])
  ok=rc==0 and v.get('status')=='PASS' and v.get('approval')=='APPROVED'
  rows.append(dict(problem=id,variant='VALIDATE',status='PASS'if ok else 'FAIL',exit=rc,reason=''if ok else 'Require status PASS and approval APPROVED'))
  print(f'VALIDATE {id}: {rows[-1]["status"]}',flush=True)
 save()
 if any(r['status']=='FAIL'for r in rows):print('Validation failed. Read logs:',result);return 1
 if a.mode=='validate':print('Results:',result);return 0
 rc,doctor=cli('doctor',['doctor'])
 if rc!=0 or doctor.get('status')!='PASS':
  rows.extend(dict(problem=e['problem'],variant=e['variant'],status='BLOCKED',expected=e['expectedAssessment'],exit=rc,reason='doctor did not PASS')for e in entries);save();print('BLOCKED: doctor did not PASS. Results:',result);return 3
 for e in entries:
  label=e['problem']+'-'+e['variant'];run=result/'runs'/label
  rc,v=cli(label,['grade','run','--submission',str(ROOT/e['submission']),'--problem',str(ROOT/'problems'/f'{e["problem"]}.{a.problem_format}'),'--output',str(run)])
  report=run/'report.json'
  if report.is_file():
   try:v=json.loads(report.read_text(encoding='utf-8'))
   except (ValueError,OSError):v={}
  actual=v.get('assessmentStatus');score=(v.get('score')or{}).get('total')
  if rc==3 or actual=='NOT_GRADED':status='BLOCKED';reason='Infrastructure/pipeline did not grade submission'
  else:
   ok=rc==0 and actual==e['expectedAssessment'] and isinstance(score,(int,float)) and abs(score-e['expectedScore'])<1e-6
   if e['variant']=='AC':ok=ok and len(v.get('tests',[]))==15 and all(t.get('assessmentStatus')=='ACCEPTED'for t in v.get('tests',[]))
   erc,ev=cli(label+'-verify',['evidence','verify','--run',str(run)])if report.is_file()else(5,{})
   ok=ok and erc==0;status='PASS'if ok else 'FAIL';reason=''if ok else 'Verdict, score, test count, or evidence differs from expectation'
  rows.append(dict(problem=e['problem'],variant=e['variant'],status=status,expected=e['expectedAssessment'],actual=actual,score=score,exit=rc,reason=reason,run=str(run)))
  save();print(f'{label}: {status}; verdict={actual}; score={score}',flush=True)
 print('Results:',result)
 return 1 if any(r['status']=='FAIL'for r in rows)else 3 if any(r['status']=='BLOCKED'for r in rows)else 0
if __name__=='__main__':sys.exit(main())
