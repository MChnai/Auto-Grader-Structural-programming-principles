#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";double a,b,c,d;in>>a>>b>>c>>d;auto d2=[](double x,double y){return x*x+y*y;};o<<sqrt(d2(a-c,b-d))<<"\n";}
