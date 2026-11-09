#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";struct Fraction{long long a,b;};int n;in>>n;Fraction s{0,1};while(n--){Fraction f;in>>f.a>>f.b;s={s.a*f.b+f.a*s.b,s.b*f.b};auto g=gcd(abs(s.a),abs(s.b));s.a/=g;s.b/=g;if(s.b<0){s.a=-s.a;s.b=-s.b;}}o<<s.a<<" "<<s.b<<"\n";}
