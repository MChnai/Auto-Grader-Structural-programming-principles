#include <bits/stdc++.h>
#include "solution.h"
using namespace std;
string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}
bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}
void run(istream& in,ostream& o){o<<"Ket qua: ";struct Student{double score;};Student s;in>>s.score;double x=s.score;o<<(x>=9?"XUAT_SAC":x>=8?"GIOI":x>=7?"KHA":x>=6.5?"TRUNG_BINH_KHA":x>=5?"TRUNG_BINH":x>=3?"YEU":"KEM")<<"\n";}
