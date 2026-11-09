#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";int n;in>>n;vector<long long>a(n);for(auto &v:a)in>>v;set<long long>s;bool first=true;for(auto v:a)if(s.insert(v).second){if(!first)o<<" ";o<<v;first=false;}o<<"\n";}
