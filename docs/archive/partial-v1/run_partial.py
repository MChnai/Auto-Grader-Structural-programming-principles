#!/usr/bin/env python3
"""Verify scores 2, 4, 8 through the AutoGrader CLI and Docker."""
import argparse,datetime,json,os,subprocess,sys,csv
from pathlib import Path
ROOT=Path(__file__).resolve().parent

def main():
 p=argparse.ArgumentParser(description=__doc__);p.add_argument('--jar',required=True,type=Path);p.add_argument('--image');p.add_argument('--results',type=Path);a=p.parse_args()
 jar=a.jar.resolve()
 if not jar.is_file():p.error('JAR not found: '+str(jar))
 image=a.image or os.environ.get('AUTOGRADER_SANDBOX_IMAGE')
 imagefile=jar.parent.parent/'workspace/sandbox-image.txt'
 if not image and imagefile.is_file():image=imagefile.read_text(encoding='utf-8-sig').strip()
 if not image:p.error('Pass --image sha256:... or set AUTOGRADER_SANDBOX_IMAGE')
 result=(a.results or ROOT/'results'/datetime.datetime.now().strftime('%Y%m%d-%H%M%S-%f')).resolve();result.mkdir(parents=True,exist_ok=False);(result/'logs').mkdir();(result/'runs').mkdir()
 base=['java','-jar',str(jar),'--image',image]
 def call(label,args):
  r=subprocess.run(base+args,cwd=ROOT,capture_output=True,timeout=1800)
  (result/'logs'/f'{label}.stdout.json').write_bytes(r.stdout);(result/'logs'/f'{label}.stderr.txt').write_bytes(r.stderr)
  try:obj=json.loads(r.stdout.decode('utf-8-sig'))
  except (ValueError,UnicodeError):obj={}
  return r.returncode,obj,r
 manifest=json.loads((ROOT/'cases.json').read_text(encoding='utf-8'));problem=ROOT/manifest['problem']
 rc,v,r=call('validate',['problem','validate',str(problem)])
 if rc or v.get('status')!='PASS' or v.get('approval')!='APPROVED':
  print('Validation failed:',r.stdout.decode('utf-8',errors='replace'),r.stderr.decode('utf-8',errors='replace'));print('Logs:',result);return 1
 rc,v,r=call('doctor',['doctor'])
 if rc or v.get('status')!='PASS':
  print('BLOCKED: doctor did not PASS');print(r.stdout.decode('utf-8',errors='replace'));print(r.stderr.decode('utf-8',errors='replace'));print('Logs:',result);return 3
 rows=[]
 def save():
  (result/'summary.json').write_text(json.dumps(dict(results=rows),ensure_ascii=False,indent=2),encoding='utf-8')
  with (result/'summary.csv').open('w',encoding='utf-8-sig',newline='')as f:
   w=csv.DictWriter(f,fieldnames=['id','status','expectedScore','actualScore','acceptedTests','totalTests','assessmentStatus','run']);w.writeheader();w.writerows(rows)
 for c in manifest['cases']:
  run=result/'runs'/c['id'];rc,v,r=call(c['id'],['grade','run','--submission',str(ROOT/c['zip']),'--problem',str(problem),'--output',str(run)])
  report=run/'report.json'
  if report.is_file():v=json.loads(report.read_text(encoding='utf-8-sig'))
  actual=v.get('assessmentStatus');score=(v.get('score')or{}).get('total');accepted=sum(t.get('assessmentStatus')=='ACCEPTED'for t in v.get('tests',[]));total=len(v.get('tests',[]))
  if rc==3 or actual=='NOT_GRADED':status='BLOCKED'
  else:
   ok=rc==0 and actual==c['expectedAssessment']and isinstance(score,(int,float))and abs(score-c['expectedScore'])<1e-6 and accepted==c['expectedAcceptedTests']and total==15
   erc,_,_=call(c['id']+'-evidence',['evidence','verify','--run',str(run)])if report.is_file()else(5,{},None)
   status='PASS'if ok and erc==0 else 'FAIL'
  rows.append(dict(id=c['id'],status=status,expectedScore=c['expectedScore'],actualScore=score,acceptedTests=accepted,totalTests=total,assessmentStatus=actual,run=str(run)));save()
  print(f'{c["id"]}: {status}; verdict={actual}; accepted={accepted}/{total}; score={score}',flush=True)
 print('Results:',result)
 return 1 if any(x['status']=='FAIL'for x in rows)else 3 if any(x['status']=='BLOCKED'for x in rows)else 0
if __name__=='__main__':
 try:sys.exit(main())
 except (OSError,ValueError,subprocess.TimeoutExpired)as ex:print('Runner error:',str(ex),file=sys.stderr);sys.exit(3)
