#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";struct Fraction{long long a,b;};Fraction f;in>>f.a>>f.b;long long g=gcd(abs(f.a),abs(f.b));f.a/=g;f.b/=g;if(f.b<0){f.a=-f.a;f.b=-f.b;}o<<f.a<<" "<<f.b<<"\n";}
