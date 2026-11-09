#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";int n;in>>n;int c;while(in>>c&&c){long long v=0;if(c==1)v=prime(n);if(c==2)for(int i=1;i<=n;i++)v+=prime(i);if(c==3)for(int i=2;i<=n;i++)if(n%i==0&&prime(i))v+=i;o<<v<<"\n";}}
