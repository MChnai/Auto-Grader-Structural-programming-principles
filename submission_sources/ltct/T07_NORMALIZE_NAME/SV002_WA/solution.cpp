#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";string s,w;getline(in,s);istringstream ss(s);bool first=true;while(ss>>w){for(auto&c:w)c=tolower((unsigned char)c);w[0]=toupper((unsigned char)w[0]);if(!first)o<<" ";o<<w;first=false;}o<<"\n";}
