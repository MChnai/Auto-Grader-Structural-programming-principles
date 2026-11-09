#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";int r,c;in>>r>>c;vector<int>a(r*c),b(r*c);for(auto &v:a)in>>v;for(auto &v:b)in>>v;for(int i=0;i<r;i++){for(int j=0;j<c;j++)o<<(j?" ":"")<<a[i*c+j]+b[i*c+j];o<<"\n";}}
