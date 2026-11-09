#!/usr/bin/env python3
"""Analyze measured paired unit means. Requires real records with evidence IDs; generates no data."""
import argparse,csv,json,random,statistics,sys
from collections import defaultdict
from pathlib import Path
def analyze(rows,baseline,treatment,seed=20261108,repeats=10000):
 grouped=defaultdict(lambda:defaultdict(list));excluded=0
 for row in rows:
  if row['status']!='OBSERVED':excluded+=1;continue
  if not row.get('evidenceId'):raise ValueError('observed metric lacks evidenceId')
  value=float(row['value'])
  if not __import__('math').isfinite(value):raise ValueError('non-finite metric')
  grouped[row['unitId']][row['configuration']].append(value)
 diffs=[]
 for unit,configs in sorted(grouped.items()):
  if baseline in configs and treatment in configs:diffs.append(statistics.mean(configs[treatment])-statistics.mean(configs[baseline]))
  else:excluded+=1
 if len(diffs)<2:return {'status':'INCONCLUSIVE','independentPairedUnits':len(diffs),'excluded':excluded,'reason':'at least two independent paired units required'}
 rng=random.Random(seed);boot=sorted(statistics.mean(rng.choices(diffs,k=len(diffs))) for _ in range(repeats))
 return {'status':'ANALYZED','independentPairedUnits':len(diffs),'excluded':excluded,'pairedMeanDelta':statistics.mean(diffs),'pairedMedianDelta':statistics.median(diffs),'ci95':[boot[int(.025*repeats)],boot[min(repeats-1,int(.975*repeats))]],'seed':seed,'bootstrapReplicates':repeats,'unit':'caller-specified independent unit; validate lineage externally'}
def main():
 p=argparse.ArgumentParser();p.add_argument('csv');p.add_argument('--baseline',required=True);p.add_argument('--treatment',required=True);p.add_argument('--output',required=True);a=p.parse_args()
 with open(a.csv,newline='',encoding='utf-8') as f:r=analyze(list(csv.DictReader(f)),a.baseline,a.treatment)
 Path(a.output).write_text(json.dumps(r,indent=2)+'\n');return 0 if r['status']=='ANALYZED' else 4
if __name__=='__main__':sys.exit(main())
