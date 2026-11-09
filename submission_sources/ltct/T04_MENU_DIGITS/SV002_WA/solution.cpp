#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";long long n;in>>n;int c;while(in>>c&&c){string s=to_string(n);if(c==1)o<<s.size();if(c==2){reverse(s.begin(),s.end());o<<stoll(s);}if(c==3){int z=0;for(char v:s)z+=v-'0';o<<z;}o<<"\n";}}
