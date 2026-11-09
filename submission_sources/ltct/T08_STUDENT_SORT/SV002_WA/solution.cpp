#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";struct Student{string id;double score;};int n;in>>n;vector<Student>a(n);for(auto&v:a)in>>v.id>>v.score;sort(a.begin(),a.end(),[](Student a,Student b){return a.score!=b.score?a.score>b.score:a.id<b.id;});for(int i=0;i<n;i++)o<<(i?" ":"")<<a[i].id;o<<"\n";}
