#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";int n;in>>n;long long *a=new long long[n];for(int i=0;i<n;i++)in>>a[i];long long s=0;for(int i=1;i<n;i++)s=max(s,llabs(a[i]-a[i-1]));o<<s<<"\n";delete[]a;}
