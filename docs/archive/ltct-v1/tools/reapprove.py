#!/usr/bin/env python3
"""Re-freeze a reviewed JSON suite. Not an oracle or a digital signature."""
import argparse,json,hashlib
from pathlib import Path
p=argparse.ArgumentParser(description=__doc__);p.add_argument('--input',required=True,type=Path);p.add_argument('--output',required=True,type=Path);p.add_argument('--reviewed-by',required=True);p.add_argument('--version',required=True);a=p.parse_args()
if not a.reviewed_by.strip()or not a.version.strip():p.error('reviewed-by and version cannot be blank')
v=json.loads(a.input.read_text(encoding='utf-8-sig'));v['version']=a.version;v['suite']['version']=a.version;v['suite']['approvedBy']=a.reviewed_by
v['suite']['approvalHash']=hashlib.sha256(json.dumps(v['suite']['tests'],sort_keys=True,ensure_ascii=False,separators=(',',':')).encode('utf-8')).hexdigest()
# Do not overwrite an old approved version.
with a.output.open('x',encoding='utf-8')as f:json.dump(v,f,ensure_ascii=False,indent=2);f.write('\n')
print(a.output)
