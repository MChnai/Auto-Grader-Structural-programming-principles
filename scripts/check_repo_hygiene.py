#!/usr/bin/env python3
import subprocess,sys
from pathlib import Path
root=Path(__file__).resolve().parents[1]
p=subprocess.run(['git','-C',str(root),'ls-files','-z'],capture_output=True,check=True)
tracked=[x for x in p.stdout.decode().split('\0') if x];errors=[]
for name in tracked:
 f=Path(name)
 if 'target' in f.parts or f.suffix.lower() in {'.jar','.class','.war','.exe'}:errors.append(name)
for path in (root/'src/main/java').rglob('*.java'):
 text=path.read_text()
 if 'new ProcessBuilder' in text and path.name!='ProcessIo.java':errors.append(str(path.relative_to(root)))
 if 'NativeProcessExecutor' in text or 'javax.swing' in text or 'org.springframework' in text:errors.append(str(path.relative_to(root)))
print('PASS' if not errors else 'FAIL',{'trackedFiles':len(tracked),'errors':errors})
sys.exit(1 if errors else 0)
