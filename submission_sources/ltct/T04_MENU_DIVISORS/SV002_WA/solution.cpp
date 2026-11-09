#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";int n;in>>n;int c;while(in>>c&&c){long long v=0;if(c==3){v=1;while(v*2<=n)v*=2;}else for(int d=1;d<=n;d++)if(n%d==0)v+=(c==1?1:d);o<<v<<"\n";}}
