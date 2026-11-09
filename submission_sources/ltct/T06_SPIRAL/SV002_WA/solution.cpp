#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";int n;in>>n;vector<vector<int>>a(n,vector<int>(n));int t=0,b=n-1,l=0,r=n-1,v=1;while(t<=b&&l<=r){for(int j=l;j<=r;j++)a[t][j]=v++;t++;for(int i=t;i<=b;i++)a[i][r]=v++;r--;if(t<=b){for(int j=r;j>=l;j--)a[b][j]=v++;b--;}if(l<=r){for(int i=b;i>=t;i--)a[i][l]=v++;l++;}}for(auto row:a){for(int j=0;j<n;j++)o<<(j?" ":"")<<row[j];o<<"\n";}}
