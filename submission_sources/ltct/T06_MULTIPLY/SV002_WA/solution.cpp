#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";int r,k,c;in>>r>>k>>c;vector<vector<long long>>a(r,vector<long long>(k)),b(k,vector<long long>(c));for(auto&row:a)for(auto&v:row)in>>v;for(auto&row:b)for(auto&v:row)in>>v;for(int i=0;i<r;i++){for(int j=0;j<c;j++){long long s=0;for(int h=0;h<k;h++)s+=a[i][h]*b[h][j];o<<(j?" ":"")<<s;}o<<"\n";}}
