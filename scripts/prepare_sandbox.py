#!/usr/bin/env python3
"""Resolve a compiler base, build the trusted sandbox image, and record its immutable ID."""
import argparse,json,re,subprocess,sys
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
def run(*args):
 p=subprocess.run(args,cwd=ROOT,text=True,capture_output=True)
 if p.returncode:raise RuntimeError(f"{args[0]} failed with code {p.returncode}\n{p.stderr[-2000:]}")
 return p.stdout.strip()
def main():
 p=argparse.ArgumentParser();p.add_argument('--base-image',default='gcc:13-bookworm');a=p.parse_args()
 if not re.fullmatch(r'[A-Za-z0-9._:/@-]+',a.base_image):p.error('invalid base image reference')
 try:
  run('docker','info');run('docker','pull',a.base_image)
  digests=json.loads(run('docker','image','inspect','--format','{{json .RepoDigests}}',a.base_image))
  if not digests:raise RuntimeError('base image has no repository digest')
  base=digests[0]
  if not re.fullmatch(r'.+@sha256:[a-f0-9]{64}',base):raise RuntimeError('base image digest is invalid')
  print('Building trusted sandbox toolchain from pinned base. This can take several minutes.',flush=True)
  subprocess.run(['docker','build','--build-arg','BASE_IMAGE='+base,'-f','docker/Dockerfile','-t','autograder-x-sandbox:local','.'],cwd=ROOT,check=True)
  image=run('docker','image','inspect','--format','{{.Id}}','autograder-x-sandbox:local')
  if not re.fullmatch(r'sha256:[a-f0-9]{64}',image):raise RuntimeError('built image ID is invalid')
  output=ROOT/'workspace';output.mkdir(exist_ok=True)
  (output/'sandbox-image.json').write_text(json.dumps({'schemaVersion':1,'baseDigest':base,'imageId':image,'toolchainBuild':'apt packages resolved during build; runtime image pinned; not a bit-identical image-build claim'},indent=2)+'\n')
  (output/'sandbox-image.txt').write_text(image+'\n')
  print('Sandbox image ID:',image)
  print('Run doctor with --image using the ID above, then the Docker integration profile.')
  return 0
 except Exception as e:
  print('BLOCKED:',e,file=sys.stderr);return 3
if __name__=='__main__':sys.exit(main())
