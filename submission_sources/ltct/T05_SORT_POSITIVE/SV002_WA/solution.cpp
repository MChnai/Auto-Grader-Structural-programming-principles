#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";int n;in>>n;vector<long long>a(n);for(auto &v:a)in>>v;vector<long long>b;for(auto v:a)if(v>0)b.push_back(v);sort(b.begin(),b.end());int j=0;for(auto &v:a)if(v>0)v=b[j++];for(int i=0;i<n;i++)o<<(i?" ":"")<<a[i];o<<"\n";}
