#!/usr/bin/env python3
"""Check package bytes, suite hashes, exported tests and ZIP/source consistency."""
from pathlib import Path
import hashlib,json,zipfile
R=Path(__file__).resolve().parents[1]
def main():
 manifest=json.loads((R/'manifest.json').read_text(encoding='utf-8'));tests=0
 for f in sorted((R/'problems').glob('*.json')):
  p=json.loads(f.read_text(encoding='utf-8'));suite=p['suite']['tests'];tests+=len(suite)
  assert p['schemaVersion']==1 and len(suite)==15 and len({t['id']for t in suite})==15,f
  h=hashlib.sha256(json.dumps(suite,sort_keys=True,ensure_ascii=False,separators=(',',':')).encode()).hexdigest()
  assert h==p['suite']['approvalHash'],f
  for i,t in enumerate(suite,1):
   for ext,key in [('in','input'),('out','expected')]:assert (R/'testcases'/p['id']/f'{i:02}.{ext}').read_text(encoding='utf-8')==t[key],(f,i,key)
 for e in manifest['entries']:
  zp=R/e['submission'];d=zp.with_suffix('')
  with zipfile.ZipFile(zp)as z:
   assert z.testzip()is None,zp
   assert set(z.namelist())=={'main.cpp','solution.cpp','solution.h'},zp
   for name in z.namelist():assert z.read(name)==(d/name).read_bytes(),(zp,name)
 checksum=R/'SHA256SUMS.txt'
 if checksum.exists():
  for line in checksum.read_text(encoding='utf-8').splitlines():
   h,name=line.split('  ',1);assert hashlib.sha256((R/name).read_bytes()).hexdigest()==h,name
 print(json.dumps(dict(status='PASS',problems=40,tests=tests,submissions=len(manifest['entries']),note='Integrity only; not AutoGrader validation or Docker grading')))
if __name__=='__main__':main()
