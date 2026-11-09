#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";long long n;in>>n;int c;while(in>>c&&c){int b=2;if(c==2)b=8;if(c==3)b=16;if(c==4)b=7;if(c==5)in>>b;o<<base(n,b)<<"\n";}}
