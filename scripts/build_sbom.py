#!/usr/bin/env python3
"""Inventory runtime Maven components present in the shaded JAR. Does not perform a CVE audit."""
from pathlib import Path
import json,zipfile,hashlib,re,datetime
root=Path(__file__).resolve().parents[1];jar=root/'target/autograder-x-cli.jar';components=[];licenses=root/'docs/third-party';licenses.mkdir(exist_ok=True)
with zipfile.ZipFile(jar) as z:
 for name in sorted(z.namelist()):
  if name.startswith('META-INF/maven/') and name.endswith('/pom.properties'):
   props=dict(line.split('=',1) for line in z.read(name).decode().splitlines() if '=' in line and not line.startswith('#'))
   g,a,v=props.get('groupId'),props.get('artifactId'),props.get('version')
   if not all([g,a,v]) or a=='autograder-x':continue
   component={'type':'library','group':g,'name':a,'version':v,'purl':f'pkg:maven/{g}/{a}@{v}','bom-ref':f'{g}:{a}:{v}'}
   original=Path.home()/'.m2/repository'/Path(*g.split('.'))/a/v/f'{a}-{v}.jar'
   if original.exists():
    component['hashes']=[{'alg':'SHA-256','content':hashlib.sha256(original.read_bytes()).hexdigest()}]
    with zipfile.ZipFile(original) as dep:
     for item in dep.namelist():
      if re.fullmatch(r'META-INF/(LICENSE|NOTICE)(\.[A-Za-z]+)?',item,re.I):(licenses/(a+'-'+v+'-'+Path(item).name)).write_bytes(dep.read(item))
   components.append(component)
# Some dependencies (notably Picocli) omit Maven properties from their JAR.
import xml.etree.ElementTree as ET
ns={'m':'http://maven.apache.org/POM/4.0.0'}
for dep in ET.parse(root/'pom.xml').getroot().findall('m:dependencies/m:dependency',ns):
 def field(name):return dep.findtext('m:'+name,default='',namespaces=ns)
 g,a,v=field('groupId'),field('artifactId'),field('version')
 if field('scope')=='test' or any(c['group']==g and c['name']==a for c in components):continue
 original=Path.home()/'.m2/repository'/Path(*g.split('.'))/a/v/f'{a}-{v}.jar'
 component={'type':'library','group':g,'name':a,'version':v,'purl':f'pkg:maven/{g}/{a}@{v}','bom-ref':f'{g}:{a}:{v}'}
 if original.exists():
  component['hashes']=[{'alg':'SHA-256','content':hashlib.sha256(original.read_bytes()).hexdigest()}]
  with zipfile.ZipFile(original) as depjar:
   for item in depjar.namelist():
    if re.fullmatch(r'(META-INF/)?(LICENSE|NOTICE)(\.[A-Za-z]+)?',item,re.I):(licenses/(a+'-'+v+'-'+Path(item).name)).write_bytes(depjar.read(item))
 components.append(component)
bom={'bomFormat':'CycloneDX','specVersion':'1.5','version':1,'metadata':{'timestamp':datetime.datetime.now(datetime.timezone.utc).isoformat().replace('+00:00','Z'),'component':{'type':'application','group':'vn.edu.dlu','name':'autograder-x','version':'0.3.0','hashes':[{'alg':'SHA-256','content':hashlib.sha256(jar.read_bytes()).hexdigest()}]},'properties':[{'name':'inventoryMethod','value':'Shaded Maven properties plus direct POM dependencies; runtime components only'},{'name':'vulnerabilityAudit','value':'NOT_RUN'},{'name':'dependencyGraph','value':'NOT_AUDITED'}]},'components':components}
(root/'sbom.json').write_text(json.dumps(bom,indent=2)+'\n');print('Runtime components:',len(components))
