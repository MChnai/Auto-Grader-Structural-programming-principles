#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";int n;in>>n;vector<long long>a(n);for(auto &v:a)in>>v;map<long long,int>m;for(auto v:a)m[v]++;long long best=0;int c=0;for(auto [v,k]:m)if(k>c){c=k;best=v;}o<<best<<" "<<c<<"\n";}
