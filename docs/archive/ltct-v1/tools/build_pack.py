from pathlib import Path
import json, yaml, hashlib, zipfile, math, random, fractions, textwrap
import argparse
parser=argparse.ArgumentParser(description='Rebuild the demonstration pack in a NEW directory (requires PyYAML).')
parser.add_argument('--output',required=True,type=Path)
R=parser.parse_args().output
R.mkdir(parents=True,exist_ok=False)
rng=random.Random(20261109); tasks=[]
def out(x):
    if isinstance(x,(tuple,list)):return ' '.join(map(str,x))+'\n'
    return str(x)+'\n'
def arr(a):return str(len(a))+'\n'+' '.join(map(str,a))+'\n'
def add(id,title,page,contract,body,inputs,oracle,flt=False):
    assert len(inputs)>=10,(id,len(inputs))
    tasks.append(dict(id=id,title=title,page=page,contract=contract,body=body,inputs=inputs,oracle=oracle,flt=flt))
def ints(xs):return [out(x) for x in xs]
nums=[1,2,3,6,9,10,12,28,99,120,1000,12345,999999,1000000,496]
pairs=[(1,1),(0,1),(-1,2),(7,3),(-7,3),(7,-3),(-7,-3),(100,10),(999,7),(1000000,999),(-1000000,23),(42,-5),(0,-7),(11,11),(9,2)]
def arith(s):
    a,b=map(int,s.split());q=abs(a)//abs(b)*(1 if a*b>=0 else -1);return out([a+b,a-b,a*b,q,a-q*b])
add('T01_ARITH','Năm phép toán số nguyên',26,'Hai số nguyên x, y; |x|,|y| <= 10^6, y != 0. Xuất x+y, x-y, x*y, x/y, x%y trên một dòng; chia nguyên làm tròn về 0.', 'long long a,b;in>>a>>b;o<<a+b<<" "<<a-b<<" "<<a*b<<" "<<a/b<<" "<<a%b<<"\\n";',ints(pairs),arith)
tri=[(3,4,5),(5,5,6),(1,1,1),(2,3,4),(5,12,13),(8,15,17),(7,24,25),(10,10,12),(9,10,11),(6,8,10),(13,14,15),(20,21,29),(100,100,100),(2,2,3),(10,11,20)]
def triangle(s):
 a,b,c=map(float,s.split());p=(a+b+c)/2;return out([2*p,math.sqrt(p*(p-a)*(p-b)*(p-c))])
add('T01_TRIANGLE','Chu vi và diện tích tam giác',26,'Ba cạnh nguyên 1..1000, luôn tạo tam giác không suy biến. Xuất chu vi rồi diện tích Heron.', 'double a,b,c;in>>a>>b>>c;double p=(a+b+c)/2;o<<a+b+c<<" "<<sqrt(p*(p-a)*(p-b)*(p-c))<<"\\n";',ints(tri),triangle,True)
add('T01_TIME','Đổi giây thành giờ:phút:giây',26,'n trong 0..10^9 giây. Xuất h:m:s, không thêm số 0 vào trước và không lấy giờ modulo 24. Mở rộng miền số giây để thử n=0.', 'long long n;in>>n;o<<n/3600<<":"<<n%3600/60<<":"<<n%60<<"\\n";',ints([0,1,59,60,61,3599,3600,3661,3770,86399,86400,90000,1000000000,7200,3601]),lambda s:out(f'{int(s)//3600}:{int(s)%3600//60}:{int(s)%60}'))
powdata=[(a,b,n) for a,b,n in [(0,1,1),(1,2,0),(-2,3,2),(-2,3,3),(2,2,10),(1,1,20),(-1,-1,7),(0,0,2),(3,4,2),(2,3,4),(5,6,3),(-3,-4,2),(10,10,6),(2,-2,5),(0,3,3)]]
add('T01_POWER','Tổng hai lũy thừa',27,'x,y nguyên -10..10; n nguyên 0..20; không có 0^0. Xuất x^n+y^n bằng số thực.', 'double x,y;int n;in>>x>>y>>n;o<<pow(x,n)+pow(y,n)<<"\\n";',ints(powdata),lambda s:out((lambda a,b,n:a**n+b**n)(*map(int,s.split()))),True)
rs=[0,0.1,0.5,1,2,3,5,7.5,10,12.25,20,50,100,500,1000]
add('T02_CIRCLE','Hàm tính chu vi, diện tích hình tròn',44,'r thực trong 0..1000. Dùng PI=3.1415926 đúng hằng số giáo trình; xuất chu vi và diện tích. Cho phép r=0 để kiểm tra biên.', 'double r;in>>r;auto cv=[](double r){return 2*3.1415926*r;};auto dt=[](double r){return 3.1415926*r*r;};o<<cv(r)<<" "<<dt(r)<<"\\n";',ints(rs),lambda s:out([2*3.1415926*float(s),3.1415926*float(s)**2]),True)
traps=[(a,b,h) for a,b,h in [(10,4,4),(5,5,2),(2,1,1),(20,10,7),(100,1,2),(8,6,3),(9,3,4),(12,4,3),(2,2,10),(50,40,12),(7,1,4),(100,100,100),(11,6,2),(10,8,0.5),(4,2,8)]]
def trapezoid(s):
 a,b,h=map(float,s.split());return out([a+b+2*math.hypot((a-b)/2,h),(a+b)*h/2])
add('T02_TRAPEZOID','Hình thang cân',45,'a,b,h thực; 0<b<=a<=1000, 0<h<=1000. Xuất chu vi, diện tích; cạnh bên sqrt(h^2+((a-b)/2)^2).','double a,b,h;in>>a>>b>>h;double c=hypot(h,(a-b)/2);o<<a+b+2*c<<" "<<(a+b)*h/2<<"\\n";',ints(traps),trapezoid,True)
cyl=[(r,h) for r,h in [(1,1),(2,3),(0.5,10),(10,0.5),(3,4),(7,9),(10,10),(100,100),(0.1,0.1),(2.5,3.5),(1,100),(100,1),(20,30),(6,8),(4,5)]]
def cylinder(s):
 r,h=map(float,s.split());p=3.1415926;return out([2*p*r,p*r*r,2*p*r*h,2*p*r*(r+h),p*r*r*h])
add('T02_CYLINDER','Các đại lượng của hình trụ',46,'r,h thực trong (0,1000]. Xuất: chu vi đáy, diện tích đáy, diện tích xung quanh, diện tích toàn phần, thể tích. PI=3.1415926.','double r,h;in>>r>>h;const double p=3.1415926;o<<2*p*r<<" "<<p*r*r<<" "<<2*p*r*h<<" "<<2*p*r*(r+h)<<" "<<p*r*r*h<<"\\n";',ints(cyl),cylinder,True)
coords=[(0,0,3,4),(1,1,1,1),(-1,-1,2,3),(0,0,1,1),(10,5,-10,-5)]+[tuple(rng.randint(-1000,1000) for _ in range(4)) for _ in range(10)]
add('T02_DISTANCE','Khoảng cách hai điểm',47,'xa ya xb yb thực trong [-1000,1000]. Xuất khoảng cách Euclid.','double a,b,c,d;in>>a>>b>>c>>d;auto d2=[](double x,double y){return x*x+y*y;};o<<sqrt(d2(a-c,b-d))<<"\\n";',ints(coords),lambda s:out((lambda a,b,c,d:math.hypot(a-c,b-d))(*map(float,s.split()))),True)
lin=[(0,0),(0,1),(0,-1),(1,0),(1,1),(2,4),(-2,4),(4,-2),(3,1),(100,1),(-1,-1),(5,20),(10,-30),(7,0),(6,9)]
def linear(s):
 a,b=map(float,s.split());return out('INFINITE' if a==b==0 else 'NONE' if a==0 else f'ONE {-b/a:.9f}')
add('T03_LINEAR','Phương trình bậc nhất',69,'a,b nguyên -1000..1000. a=b=0: INFINITE; a=0,b!=0: NONE; còn lại ONE x với x=-b/a in đúng 9 chữ số thập phân. Dùng TRAILING vì đầu ra có cả nhãn và số.','double a,b;in>>a>>b;if(a==0)o<<(b==0?"INFINITE":"NONE")<<"\\n";else o<<"ONE "<<fixed<<setprecision(9)<<(-b/a==0?0:-b/a)<<"\\n";',ints(lin),linear)
# Normalize negative zero in Python, matching C++.
tasks[-1]['oracle']=lambda s: (lambda a,b:out('INFINITE' if a==b==0 else 'NONE' if a==0 else f'ONE {0.0 if b==0 else -b/a:.9f}'))(*map(float,s.split()))
calc=[(a,b,k) for a,b,k in [(2,3,'+'),(2,3,'-'),(2,3,'*'),(2,3,'/'),(-5,2,'/'),(1,-2,'-'),(-3,-4,'*'),(100,10,'/'),(0.5,2,'+'),(4,5,'?'),(6,7,'+'),(10,4,'/'),(-8,3,'+'),(9,2,'*'),(2,9,'-')]]
def calculator(s):
 a,b,k=s.split();a=float(a);b=float(b);return out({'+':lambda:a+b,'-':lambda:a-b,'*':lambda:a*b,'/':lambda:a/b}.get(k,lambda:0)())
add('T03_CALCULATOR','Máy tính dùng switch',69,'x y k; x,y thực khác 0, |x|,|y|<=1000; k là +,-,*,/ hoặc ?. Với ? xuất 0, theo nhánh mặc định giáo trình.','double x,y;char k;in>>x>>y>>k;switch(k){case \'+\':o<<x+y;break;case \'-\':o<<x-y;break;case \'*\':o<<x*y;break;case \'/\':o<<x/y;break;default:o<<0;}o<<"\\n";',ints(calc),calculator,True)
def base(n,b):
 if not n:return '0'
 ans=''
 while n:ans='0123456789ABCDEF'[n%b]+ans;n//=b
 return ans
bases=[(n,b) for n,b in [(1,2),(2,2),(10,2),(12609,8),(255,16),(16,16),(7,7),(100,10),(1000,3),(999999,16),(1000000,2),(17,4),(81,9),(31,16),(999,7)]]
basecpp='string base(long long n,int b){string s;do{s="0123456789ABCDEF"[n%b]+s;n/=b;}while(n);return s;}'
primecpp='bool prime(long long n){if(n<2)return false;for(long long d=2;d*d<=n;++d)if(n%d==0)return false;return true;}'
add('T03_BASE','Đổi cơ số 2 đến 16',70,'n nguyên 1..10^6, b nguyên 2..16. Xuất biểu diễn cơ số b, chữ A..F viết hoa, không thêm tiền tố.','long long n;int b;in>>n>>b;o<<base(n,b)<<"\\n";',ints(bases),lambda s:out(base(*map(int,s.split()))))
add('T03_PERFECT','Kiểm tra số hoàn chỉnh',71,'n nguyên 1..10^6. Xuất 1 nếu tổng ước dương nhỏ hơn n bằng n, ngược lại 0.','int n;in>>n;long long s=0;for(int d=1;d<n;++d)if(n%d==0)s+=d;o<<(s==n)<<"\\n";',ints(nums),lambda s:out(int(sum(d for d in range(1,int(s)) if int(s)%d==0)==int(s))))
# Menu: n followed by commands, 0 terminates. Full sessions, repeated commands.
def menus(commands):return [f'{n}\n'+out(cmds) for n,cmds in commands]
menuinputs=menus([(n,[1,2,3,0]) for n in nums[:12]]+[(120,[3,2,1,3,0]),(1,[0]),(999,[1,1,2,0])])
def menudigits(s):
 t=list(map(int,s.split()));n=t[0];v=str(n);return ''.join(out({1:len(v),2:int(v[::-1]),3:sum(map(int,v))}[c]) for c in t[1:] if c)
add('T04_MENU_DIGITS','Menu đếm, đảo và tổng chữ số',91,'Dòng đầu n nguyên 1..10^6. Tiếp theo các lựa chọn: 1 đếm chữ số, 2 đảo số (bỏ 0 ở đầu kết quả), 3 tổng chữ số, 0 thoát. Mỗi lựa chọn khác 0 xuất một dòng; không in menu hay lời nhắc. Có thể thoát ngay.','long long n;in>>n;int c;while(in>>c&&c){string s=to_string(n);if(c==1)o<<s.size();if(c==2){reverse(s.begin(),s.end());o<<stoll(s);}if(c==3){int z=0;for(char v:s)z+=v-\'0\';o<<z;}o<<"\\n";}',menuinputs,menudigits)
mb=menus([(n,[1,2,3,4,5,3,0]) for n in nums[:13]]+[(1,[0]),(255,[3,3,1,0])])
def menubase(s):
 a=list(map(int,s.split()));n=a[0];i=1;res=''
 while a[i]:
  c=a[i];i+=1;b={1:2,2:8,3:16,4:7}.get(c)
  if c==5:b=a[i];i+=1
  res+=out(base(n,b))
 return res
add('T04_MENU_BASE','Menu đổi cơ số',91,'n nguyên 1..10^6; lựa chọn 1: cơ số 2, 2: cơ số 8, 3: cơ số 16, 4: cơ số 7, 5 b: cơ số b (2..16), 0: thoát. Mỗi kết quả một dòng.','long long n;in>>n;int c;while(in>>c&&c){int b=2;if(c==2)b=8;if(c==3)b=16;if(c==4)b=7;if(c==5)in>>b;o<<base(n,b)<<"\\n";}',mb,menubase)
mp=menus([(n,[1,2,3,0]) for n in nums[:12]]+[(1,[0]),(30,[3,1,0]),(100,[2,2,0])])
def isprime(n):return n>=2 and all(n%d for d in range(2,math.isqrt(n)+1))
def menuprime(s):
 a=list(map(int,s.split()));n=a[0];return ''.join(out({1:lambda:int(isprime(n)),2:lambda:sum(isprime(i) for i in range(1,n+1)),3:lambda:sum(i for i in range(2,n+1) if n%i==0 and isprime(i))}[c]()) for c in a[1:] if c)
add('T04_MENU_PRIME','Menu số nguyên tố',92,'n nguyên 1..20000. Lựa chọn 1 kiểm tra n nguyên tố (1/0), 2 đếm số nguyên tố trong [1,n], 3 tổng các ước nguyên tố phân biệt của n, 0 thoát. Mỗi kết quả một dòng.','int n;in>>n;int c;while(in>>c&&c){long long v=0;if(c==1)v=prime(n);if(c==2)for(int i=1;i<=n;i++)v+=prime(i);if(c==3)for(int i=2;i<=n;i++)if(n%i==0&&prime(i))v+=i;o<<v<<"\\n";}',menus([(n,[1,2,3,0]) for n in [1,2,3,4,6,12,28,30,97,100,999,1000,10000]]+[(1,[0]),(30,[3,3,0])]),menuprime)
md=menus([(n,[1,2,3,0]) for n in nums[:12]]+[(1,[0]),(36,[2,1,0]),(1024,[3,3,0])])
def menudiv(s):
 a=list(map(int,s.split()));n=a[0];ds=[d for d in range(1,n+1) if n%d==0];return ''.join(out({1:len(ds),2:sum(ds),3:2**(n.bit_length()-1)}[c]) for c in a[1:] if c)
add('T04_MENU_DIVISORS','Menu ước số và lũy thừa hai',92,'n nguyên 1..10^6. Lựa chọn 1 đếm ước dương, 2 tổng ước dương (kể cả n), 3 lũy thừa 2 lớn nhất <=n, 0 thoát. Mỗi kết quả một dòng.','int n;in>>n;int c;while(in>>c&&c){long long v=0;if(c==3){v=1;while(v*2<=n)v*=2;}else for(int d=1;d<=n;d++)if(n%d==0)v+=(c==1?1:d);o<<v<<"\\n";}',md,menudiv)
arrays=[[0],[1],[-1],[1,2,1,2,0],[-5,-2,-3],[-1,0,1], [7,7,7], [2,3,5,4,11],[0,0,0], [3,-1,2,-3,1],list(range(20)),list(range(20,0,-1)),[1000000,-1000000,0],[-3,-3,2,2,0], [rng.randint(-20,20) for _ in range(100)]]
arrayread='int n;in>>n;vector<long long>a(n);for(auto &v:a)in>>v;'
arrayprint='for(int i=0;i<n;i++)o<<(i?" ":"")<<a[i];o<<"\\n";'
def parsearr(s):a=list(map(int,s.split()));return a[1:1+a[0]]
findinputs=[arr(a)+out(x) for a,x in zip(arrays,[0,2,-1,2,-2,0,7,11,1,1,19,20,-1000000,2,99])]
add('T05_FIND','Vị trí xuất hiện đầu tiên',114,'n (1..1000), n số nguyên |a[i]|<=10^6, rồi x. Xuất chỉ số đầu tiên bằng x, đánh số từ 0; không có xuất -1.',arrayread+'long long x;in>>x;int p=-1;for(int i=0;i<n;i++)if(a[i]==x){p=i;break;}o<<p<<"\\n";',findinputs,lambda s:out((lambda a,x:a.index(x) if x in a else -1)(parsearr(s),int(s.split()[-1]))))
add('T05_LAST_PRIME','Vị trí số nguyên tố cuối cùng',114,'n (1..1000), n số nguyên |a[i]|<=10^6. Xuất chỉ số 0-based của số nguyên tố cuối; không có xuất -1.',arrayread+'int p=-1;for(int i=0;i<n;i++)if(prime(a[i]))p=i;o<<p<<"\\n";',[arr(a) for a in arrays],lambda s:out(max([i for i,v in enumerate(parsearr(s)) if isprime(v)],default=-1)))
def mode(s):
 a=parsearr(s);v=min(set(a),key=lambda x:(-a.count(x),x));return out([v,a.count(v)])
add('T05_MODE','Phần tử xuất hiện nhiều nhất',114,'n (1..1000), n số nguyên |a[i]|<=10^6. Xuất giá trị và số lần xuất hiện. Nếu hòa, chọn giá trị nhỏ nhất (quy tắc bổ sung để có đáp án duy nhất).',arrayread+'map<long long,int>m;for(auto v:a)m[v]++;long long best=0;int c=0;for(auto [v,k]:m)if(k>c){c=k;best=v;}o<<best<<" "<<c<<"\\n";',[arr(a) for a in arrays],mode)
add('T05_ODD_COUNT','Đếm số lẻ trong mảng',114,'n (1..1000), n số nguyên |a[i]|<=10^6. Xuất số lượng phần tử lẻ, kể cả số âm lẻ.',arrayread+'int c=0;for(auto v:a)c+=v%2!=0;o<<c<<"\\n";',[arr(a) for a in arrays],lambda s:out(sum(v%2!=0 for v in parsearr(s))))
def sortpos(s):
 a=parsearr(s);p=iter(sorted(v for v in a if v>0));return out([next(p) if v>0 else v for v in a])
add('T05_SORT_POSITIVE','Sắp số dương, giữ vị trí phần tử khác',114,'n (1..1000), n số nguyên |a[i]|<=10^6. Chỉ sắp các số >0 tăng dần; số âm và 0 giữ nguyên vị trí. Xuất mảng một dòng.',arrayread+'vector<long long>b;for(auto v:a)if(v>0)b.push_back(v);sort(b.begin(),b.end());int j=0;for(auto &v:a)if(v>0)v=b[j++];'+arrayprint,[arr(a) for a in arrays],sortpos)
add('T05_UNIQUE','Xóa phần tử trùng, giữ lần đầu',115,'n (1..1000), n số nguyên |a[i]|<=10^6. Giữ lần xuất hiện đầu tiên, bảo toàn thứ tự. Xuất dãy còn lại một dòng.',arrayread+'set<long long>s;bool first=true;for(auto v:a)if(s.insert(v).second){if(!first)o<<" ";o<<v;first=false;}o<<"\\n";',[arr(a) for a in arrays],lambda s:out(list(dict.fromkeys(parsearr(s)))))
# Matrix tasks: 15 datasets each.
mats=[]
for r,c in [(1,1),(1,3),(3,1),(2,2),(2,3),(3,2),(3,3),(4,5),(5,4),(1,5),(5,1),(4,4),(2,4),(4,2),(6,6)]:
 mats.append([[rng.randint(-20,20) for _ in range(c)]for _ in range(r)])
def matstr(m):return f'{len(m)} {len(m[0])}\n'+''.join(out(row) for row in m)
def matparse(s):
 t=list(map(int,s.split()));r,c=t[:2];return [t[2+i*c:2+(i+1)*c]for i in range(r)]
def matout(m):return ''.join(out(row)for row in m)
add('T06_TRANSPOSE','Ma trận chuyển vị',146,'r c (1..20), rồi r*c số nguyên |a[i][j]|<=1000 theo hàng. Xuất ma trận chuyển vị gồm c dòng, mỗi dòng r số; không xuất kích thước.','int r,c;in>>r>>c;vector<vector<int>>a(r,vector<int>(c));for(auto &row:a)for(auto &v:row)in>>v;for(int j=0;j<c;j++){for(int i=0;i<r;i++)o<<(i?" ":"")<<a[i][j];o<<"\\n";}',[matstr(m) for m in mats],lambda s:matout(list(zip(*matparse(s)))))
minputs=[]
for m in mats:
 b=[[rng.randint(-20,20) for _ in row]for row in m];minputs.append(matstr(m)+matout(b))
def matadd(s):
 t=list(map(int,s.split()));r,c=t[:2];a=t[2:2+r*c];b=t[2+r*c:];return matout([[a[i*c+j]+b[i*c+j]for j in range(c)]for i in range(r)])
add('T06_ADD','Cộng hai ma trận',146,'r c (1..20), ma trận A rồi B, mỗi ma trận r*c số nguyên |v|<=1000 theo hàng. Xuất A+B gồm r dòng.','int r,c;in>>r>>c;vector<int>a(r*c),b(r*c);for(auto &v:a)in>>v;for(auto &v:b)in>>v;for(int i=0;i<r;i++){for(int j=0;j<c;j++)o<<(j?" ":"")<<a[i*c+j]+b[i*c+j];o<<"\\n";}',minputs,matadd)
multinputs=[]
for i in range(15):
 r,k,c=[rng.randint(1,5) for _ in range(3)];a=[[rng.randint(-9,9)for _ in range(k)]for _ in range(r)];b=[[rng.randint(-9,9)for _ in range(c)]for _ in range(k)];multinputs.append(f'{r} {k} {c}\n'+matout(a)+matout(b))
def multiply(s):
 t=list(map(int,s.split()));r,k,c=t[:3];a=t[3:3+r*k];b=t[3+r*k:];return matout([[sum(a[i*k+h]*b[h*c+j]for h in range(k))for j in range(c)]for i in range(r)])
add('T06_MULTIPLY','Nhân hai ma trận',146,'r k c (1..20), A kích thước r*k rồi B kích thước k*c, các phần tử nguyên |v|<=1000. Xuất A*B gồm r dòng, c số mỗi dòng.','int r,k,c;in>>r>>k>>c;vector<vector<long long>>a(r,vector<long long>(k)),b(k,vector<long long>(c));for(auto&row:a)for(auto&v:row)in>>v;for(auto&row:b)for(auto&v:row)in>>v;for(int i=0;i<r;i++){for(int j=0;j<c;j++){long long s=0;for(int h=0;h<k;h++)s+=a[i][h]*b[h][j];o<<(j?" ":"")<<s;}o<<"\\n";}',multinputs,multiply)
def spiral(s):
 n=int(s);m=[[0]*n for _ in range(n)];x=y=d=0
 for v in range(1,n*n+1):
  m[x][y]=v;dx,dy=[(0,1),(1,0),(0,-1),(-1,0)][d];xx,yy=x+dx,y+dy
  if not(0<=xx<n and 0<=yy<n)or m[xx][yy]:d=(d+1)%4;dx,dy=[(0,1),(1,0),(0,-1),(-1,0)][d]
  x+=dx;y+=dy
 return matout(m)
add('T06_SPIRAL','Điền ma trận xoắn ốc',145,'n nguyên 1..30. Điền 1..n^2 từ góc trên trái, đi sang phải rồi theo chiều kim đồng hồ. Xuất n dòng, mỗi dòng n số.','int n;in>>n;vector<vector<int>>a(n,vector<int>(n));int t=0,b=n-1,l=0,r=n-1,v=1;while(t<=b&&l<=r){for(int j=l;j<=r;j++)a[t][j]=v++;t++;for(int i=t;i<=b;i++)a[i][r]=v++;r--;if(t<=b){for(int j=r;j>=l;j--)a[b][j]=v++;b--;}if(l<=r){for(int i=b;i>=t;i--)a[i][l]=v++;l++;}}for(auto row:a){for(int j=0;j<n;j++)o<<(j?" ":"")<<row[j];o<<"\\n";}',ints(list(range(1,15))+[30]),spiral)
strings=['','a','ab','abba','Aba','hello world','  a b  ','a\tb\tc','12321','A1b2C3','   ','DLU','racecar','a a','TrAn  nGoc nHu Y']
add('T07_REVERSE','Đảo ngược chuỗi',165,'Một dòng ASCII dài 0..1000, có thể chứa dấu cách/Tab. Xuất chuỗi đảo ngược, giữ nguyên mọi ký tự. Dùng EXACT để kiểm tra cả khoảng trắng đầu/cuối.','string s;getline(in,s);reverse(s.begin(),s.end());o<<s<<"\\n";',[s+'\n'for s in strings],lambda s:out(s[:-1][::-1]))
tasks[-1]['exact']=True
add('T07_PALINDROME','Kiểm tra chuỗi đối xứng',165,'Một dòng ASCII dài 0..1000. So sánh phân biệt hoa/thường và tính cả khoảng trắng. Chuỗi rỗng được xem đối xứng. Xuất 1 hoặc 0.','string s;getline(in,s);string t=s;reverse(t.begin(),t.end());o<<(s==t)<<"\\n";',[s+'\n'for s in strings],lambda s:out(int(s[:-1]==s[:-1][::-1])))
names=['','a','NGUYEN VAN AN','  trAn   nGoc nHu y  ','\tLE\tTHI\tB\t','nGuYeN','   ','a b c','Tran Van','hoAng\tANH','  DLU','aN','aBC XYZ','one TWO three','  first  last  ']
add('T07_NORMALIZE_NAME','Chuẩn hóa tên',166,'Một dòng chỉ chứa chữ ASCII A-Z/a-z, dấu cách và Tab, dài 0..1000. Bỏ khoảng trắng thừa, nối các từ bằng một dấu cách; viết hoa chữ đầu, thường phần còn lại. Tên rỗng xuất dòng rỗng. Không xử lý Unicode có dấu.','string s,w;getline(in,s);istringstream ss(s);bool first=true;while(ss>>w){for(auto&c:w)c=tolower((unsigned char)c);w[0]=toupper((unsigned char)w[0]);if(!first)o<<" ";o<<w;first=false;}o<<"\\n";',[s+'\n'for s in names],lambda s:out(' '.join(w.capitalize()for w in s.split())));tasks[-1]['exact']=True
add('T07_WORD_COUNT','Đếm từ',166,'Một dòng ASCII dài 0..1000; từ được ngăn bởi dấu cách hoặc Tab. Xuất số từ.','string s,w;getline(in,s);istringstream ss(s);int n=0;while(ss>>w)n++;o<<n<<"\\n";',[s+'\n'for s in strings],lambda s:out(len(s.split())))
add('T07_REMOVE_DIGITS','Xóa ký tự số',166,'Một dòng ASCII dài 0..1000. Xóa ký tự 0..9, giữ nguyên các ký tự khác kể cả khoảng trắng. Xuất chuỗi còn lại.','string s;getline(in,s);for(char c:s)if(c<\'0\'||c>\'9\')o<<c;o<<"\\n";',[s+'\n'for s in strings],lambda s:out(''.join(c for c in s[:-1] if not '0'<=c<='9')));tasks[-1]['exact']=True
subs=[('',''),('abc',''),('','x'),('abc','a'),('abc','c'),('abc','d'),('ababa','aba'),('a b c','b'),('Hello','hello'),('aaaa','aa'),('12345','345'),(' x ',' '),('ab','abc'),('abcabc','bc'),('tab\tx','\t')]
add('T07_FIND_SUBSTRING','Tìm vị trí chuỗi con',166,'Hai dòng ASCII s và t, mỗi dòng dài 0..1000. Xuất vị trí 0-based đầu tiên của t trong s; không có -1; t rỗng trả 0.','string s,t;getline(in,s);getline(in,t);auto p=s.find(t);o<<(p==string::npos?-1:(int)p)<<"\\n";',[s+'\n'+t+'\n'for s,t in subs],lambda s:out(s.split('\n')[0].find(s.split('\n')[1])))
fracs=[(0,1),(0,-7),(2,4),(-2,4),(2,-4),(-2,-4),(5,7),(100,25),(9,3),(-9,3),(1,1),(1,-1),(12,18),(1000,-999),(7,49)]
add('T08_FRACTION_REDUCE','Rút gọn phân số bằng struct',187,'Tử a, mẫu b nguyên |a|,|b|<=1000, b!=0. Xuất tử và mẫu tối giản, mẫu dương; số 0 biểu diễn 0 1.','struct Fraction{long long a,b;};Fraction f;in>>f.a>>f.b;long long g=gcd(abs(f.a),abs(f.b));f.a/=g;f.b/=g;if(f.b<0){f.a=-f.a;f.b=-f.b;}o<<f.a<<" "<<f.b<<"\\n";',ints(fracs),lambda s:out((lambda f:[f.numerator,f.denominator])(fractions.Fraction(*map(int,s.split())))))
finputs=[f'2\n{a} {b}\n{c} {d}\n'for (a,b),(c,d) in zip(fracs,fracs[::-1])]
finputs[0]='1\n0 -3\n';finputs[1]='3\n1 2\n1 3\n1 6\n'
def fsum(s):
 t=list(map(int,s.split()));f=sum((fractions.Fraction(t[i],t[i+1])for i in range(1,len(t),2)),fractions.Fraction(0));return out([f.numerator,f.denominator])
add('T08_FRACTION_SUM','Tổng mảng phân số',187,'n nguyên 1..8, tiếp theo n cặp tử/mẫu nguyên có trị tuyệt đối <=10, mẫu !=0. Xuất tổng dưới dạng tử mẫu tối giản, mẫu dương.','struct Fraction{long long a,b;};int n;in>>n;Fraction s{0,1};while(n--){Fraction f;in>>f.a>>f.b;s={s.a*f.b+f.a*s.b,s.b*f.b};auto g=gcd(abs(s.a),abs(s.b));s.a/=g;s.b/=g;if(s.b<0){s.a=-s.a;s.b=-s.b;}}o<<s.a<<" "<<s.b<<"\\n";',finputs,fsum)
# Override fractionsum inputs to obey the stated <=10 domain.
tasks[-1]['inputs']=['1\n0 -3\n','3\n1 2\n1 3\n1 6\n']+[f'3\n{rng.randint(-10,10)} {rng.choice([-10,-5,-3,-1,1,2,3,5,10])}\n{rng.randint(-10,10)} 2\n{rng.randint(-10,10)} 3\n'for _ in range(13)]
students=[]
for k in range(15):
 n=[1,2,3,5,10][k%5];rows=[(str(1000000+i),rng.choice([0,3,5,6.5,7,8,9,10]))for i in range(n)];students.append(out(n)+''.join(out(row)for row in rows))
def stu_sort(s):
 t=s.split();rows=[(t[i],float(t[i+1]))for i in range(1,len(t),2)];return out([id for id,v in sorted(rows,key=lambda x:(-x[1],x[0]))])
add('T08_STUDENT_SORT','Sắp sinh viên theo điểm',186,'Bản rút gọn của quản lý sinh viên: n (1..100), mỗi dòng MSSV đúng 7 chữ số và điểm 0..10 có tối đa 1 chữ số thập phân. MSSV không trùng. Xuất các MSSV theo điểm giảm dần; hòa điểm thì MSSV tăng dần. Chỉ chọn hai trường phục vụ chức năng này.','struct Student{string id;double score;};int n;in>>n;vector<Student>a(n);for(auto&v:a)in>>v.id>>v.score;sort(a.begin(),a.end(),[](Student a,Student b){return a.score!=b.score?a.score>b.score:a.id<b.id;});for(int i=0;i<n;i++)o<<(i?" ":"")<<a[i].id;o<<"\\n";',students,stu_sort)
scores=[0,2.9,3,4.9,5,6.4,6.5,6.9,7,7.9,8,8.9,9,9.9,10]
def classify(s):
 x=float(s);return out(next(name for lim,name in [(9,'XUAT_SAC'),(8,'GIOI'),(7,'KHA'),(6.5,'TRUNG_BINH_KHA'),(5,'TRUNG_BINH'),(3,'YEU'),(0,'KEM')]if x>=lim))
add('T08_CLASSIFY','Xếp loại học lực sinh viên',186,'Một điểm trung bình 0..10 có tối đa 1 chữ số thập phân. Xuất XUAT_SAC (>=9), GIOI (>=8), KHA (>=7), TRUNG_BINH_KHA (>=6.5), TRUNG_BINH (>=5), YEU (>=3), KEM (<3).','struct Student{double score;};Student s;in>>s.score;double x=s.score;o<<(x>=9?"XUAT_SAC":x>=8?"GIOI":x>=7?"KHA":x>=6.5?"TRUNG_BINH_KHA":x>=5?"TRUNG_BINH":x>=3?"YEU":"KEM")<<"\\n";',ints(scores),classify)
dynread='int n;in>>n;long long *a=new long long[n];for(int i=0;i<n;i++)in>>a[i];'
add('T09_DYNAMIC_MEAN','Mảng động: trung bình cộng',229,'n (1..1000), n số nguyên |v|<=10^6. Xuất trung bình cộng dạng số thực. Mẫu dùng new[]/delete[]; điểm tự động chỉ xét kết quả.',dynread+'long long s=0;for(int i=0;i<n;i++)s+=a[i];o<<(double)s/n<<"\\n";delete[]a;',[arr(a)for a in arrays],lambda s:out(sum(parsearr(s))/len(parsearr(s))),True)
add('T09_DYNAMIC_SQUARES','Mảng động: tổng bình phương',229,'n (1..1000), n số nguyên |v|<=10^6. Xuất tổng bình phương bằng số nguyên 64-bit.',dynread+'long long s=0;for(int i=0;i<n;i++)s+=a[i]*a[i];o<<s<<"\\n";delete[]a;',[arr(a)for a in arrays],lambda s:out(sum(v*v for v in parsearr(s))))
add('T09_MAX_ADJACENT','Độ lệch hai phần tử liên tiếp',229,'n (2..1000), n số nguyên |v|<=10^6. Xuất max |a[i+1]-a[i]|, không xét cặp cuối-đầu.',dynread+'long long s=0;for(int i=1;i<n;i++)s=max(s,llabs(a[i]-a[i-1]));o<<s<<"\\n";delete[]a;',[arr(a if len(a)>1 else a+[0])for a in arrays],lambda s:out(max(abs(a-b)for a,b in zip(parsearr(s),parsearr(s)[1:]))))
circinputs=[arr(a)+out(1+i%len(a))for i,a in enumerate(arrays)]
def circular(s):
 a=parsearr(s);k=int(s.split()[-1]);return out(max(sum(a[(i+j)%len(a)]for j in range(k))for i in range(len(a))))
add('T09_CIRCULAR_SUM','Tổng k phần tử liên tiếp xoay vòng',229,'n (1..1000), n số nguyên |v|<=10^6, rồi k (1..n). Xuất tổng lớn nhất của k phần tử liên tiếp, cho phép đi từ cuối về đầu. Phải lấy đúng k phần tử, kể cả khi tất cả âm.',dynread+'int k;in>>k;long long best=LLONG_MIN;for(int i=0;i<n;i++){long long s=0;for(int j=0;j<k;j++)s+=a[(i+j)%n];best=max(best,s);}o<<best<<"\\n";delete[]a;',circinputs,circular)
assert len(tasks)==40,len(tasks)
# Add randomized coverage for each problem using already specified valid domains (arrays etc kept fixed).
common='#include <bits/stdc++.h>\n#include "solution.h"\nusing namespace std;\n'+basecpp+'\n'+primecpp+'\n'
main='#include <iostream>\n#include <iomanip>\n#include "solution.h"\nint main(){std::ios::sync_with_stdio(false);std::cin.tie(nullptr);std::cout<<std::setprecision(15);run(std::cin,std::cout);return 0;}\n'
header='#pragma once\n#include <iostream>\nvoid run(std::istream& in,std::ostream& o);\n'
manifest=[];catalog=[]
for task in tasks:
 id=task['id'];tests=[]
 for i,s in enumerate(task['inputs']):tests.append(dict(id=f't{i+1:02}',input=s,expected=task['oracle'](s),origin='FIXED',visibility='PUBLIC' if i<2 else 'SECRET'))
 p=dict(schemaVersion=1,id=id,version='1.0.0',language='C++',standard='c++17',constraints=dict(minN=0,maxN=100000,minValue=-1000000000,maxValue=1000000000),limits=dict(timeMs=5000,buildTimeMs=30000,memoryMb=256,pids=32,outputBytes=1000000,cpus=1.0),suite=dict(version='1.0.0',approvalHash=hashlib.sha256(json.dumps(tests,sort_keys=True,ensure_ascii=False,separators=(',',':')).encode()).hexdigest(),approvedBy='AUTO_GENERATED_DEMO_VERIFIED_LOCAL_NOT_TEACHER_APPROVAL',tests=tests),rubric=dict(id='correctness-only',version='1.0.0',maxScore=10.0,weights=dict(correctness=1.0),missingPolicy='EXCLUDE',roundingScale=2),oracle='APPROVED_OUTPUT',comparison='FLOAT' if task['flt'] else 'EXACT' if task.get('exact') else 'TRAILING',absoluteEpsilon=1e-6 if task['flt'] else 0.0,relativeEpsilon=1e-8 if task['flt'] else 0.0)
 for ext,data in [('json',json.dumps(p,ensure_ascii=False,indent=2)+'\n'),('yaml',yaml.safe_dump(p,allow_unicode=True,sort_keys=False))]:
  f=R/'problems'/f'{id}.{ext}';f.parent.mkdir(exist_ok=True);f.write_text(data,encoding='utf-8')
 doc=f'# {id} — {task["title"]}\n\nNguồn: giáo trình, chủ đề {int(id[1:3])}, trang in {task["page"]}; trang PDF {task["page"]} (đối chiếu bản đính kèm). Đây là bài được chuyển thể cho chấm tự động, không chép nguyên văn đề.\n\n## Quy ước đầu vào và đầu ra\n\n{task["contract"]}\n\nMột tiến trình xử lý một testcase. Dữ liệu hợp lệ theo miền đã nêu; không yêu cầu xử lý input sai. Không in lời nhắc.\n\n## Ví dụ\n\nInput:\n```text\n{tests[0]["input"]}```\n\nOutput:\n```text\n{tests[0]["expected"]}```\n\n## Cách chấm\n\n{len(tests)} test; thang 10; chỉ chấm tính đúng đắn; chế độ {p["comparison"]}. Mỗi test có trọng số bằng nhau. Với FLOAT: abs=1e-6, rel=1e-8.\n\nCác trường constraints của schema AutoGrader-X hiện là cấu trúc mảng số nguyên; ở bài này dùng APPROVED_OUTPUT nên miền dữ liệu thực tế được quy định ở tài liệu này. Các yêu cầu viết hàm, tổ chức menu/thư viện, sử dụng struct/con trỏ phải được kiểm tra thủ công. Mẫu AC dùng nhiều translation unit để minh họa thư viện hàm.\n\n## Bài nộp mẫu\n\n- `SV001_AC.zip`: lời giải tham chiếu, kỳ vọng ACCEPTED, 10 điểm.\n- `SV002_WA.zip`: in thêm `Ket qua: ` trước kết quả; kỳ vọng WRONG_ANSWER. Đây là lỗi định dạng có chủ ý, không phải lỗi thuật toán.\n- `SV003_CE.zip`: thiếu dấu chấm phẩy trong main; kỳ vọng COMPILE_ERROR.\n\nMẫu là dữ liệu tổng hợp, không phải bài của sinh viên thật. Nội dung SECRET đã nằm trong gói giáo viên này; không phát toàn gói cho sinh viên nếu dùng làm kiểm tra chính thức.\n'
 f=R/'statements'/f'{id}.md';f.parent.mkdir(exist_ok=True);f.write_text(doc,encoding='utf-8')
 for variant,expected in [('AC','ACCEPTED'),('WA','WRONG_ANSWER'),('CE','COMPILE_ERROR')]:
  student={'AC':'SV001','WA':'SV002','CE':'SV003'}[variant];d=R/'submissions'/id/f'{student}_{variant}';d.mkdir(parents=True,exist_ok=True)
  m=main if variant!='CE' else '#include <iostream>\nint main(){std::cout << "broken" return 0;}\n'
  body=('o<<"Ket qua: ";' if variant=='WA' else '')+task['body'];files={'main.cpp':m,'solution.h':header,'solution.cpp':common+'void run(istream& in,ostream& o){'+body+'}\n'}
  for name,data in files.items():(d/name).write_text(data,encoding='utf-8')
  zpath=d.with_suffix('.zip')
  with zipfile.ZipFile(zpath,'w',zipfile.ZIP_DEFLATED)as z:
   for name,data in files.items():z.writestr(name,data)
  manifest.append(dict(problem=id,submission=str(zpath.relative_to(R)),variant=variant,expectedAssessment=expected,expectedScore=10 if variant=='AC' else 0,reason='Đúng' if variant=='AC' else 'In dư lời nhắc' if variant=='WA' else 'Thiếu dấu chấm phẩy'))
 for i,t in enumerate(tests):
  d=R/'testcases'/id;d.mkdir(parents=True,exist_ok=True);(d/f'{i+1:02}.in').write_text(t['input'],encoding='utf-8');(d/f'{i+1:02}.out').write_text(t['expected'],encoding='utf-8')
 catalog.append(dict(id=id,title=task['title'],topic=int(id[1:3]),printedPage=task['page'],pdfPage=task['page'],testCount=len(tests),comparison=p['comparison']))
(R/'manifest.json').write_text(json.dumps(dict(schemaVersion=1,seed=20261109,entries=manifest),ensure_ascii=False,indent=2),encoding='utf-8')
(R/'catalog.json').write_text(json.dumps(catalog,ensure_ascii=False,indent=2),encoding='utf-8')
(R/'DANH_MUC_BAI.md').write_text('# Danh mục 40 bài\n\nMỗi bài có 15 test, 3 ZIP bài nộp, JSON và YAML tương đương. Trang là trang in trong giáo trình.\n\n| ID | Bài | Chủ đề | Trang | Test | So sánh |\n|---|---|---:|---:|---:|---|\n'+''.join(f'| {c["id"]} | {c["title"]} | {c["topic"]} | {c["printedPage"]} | {c["testCount"]} | {c["comparison"]} |\n'for c in catalog),encoding='utf-8')
# Persist source of generation + independent Python expected calculators for reproducibility.
(R/'tools').mkdir(exist_ok=True);(R/'tools'/'build_pack.py').write_text(Path(__file__).read_text(),encoding='utf-8')
print(json.dumps(dict(problems=len(tasks),tests=sum(len(t['inputs'])for t in tasks),submissions=len(manifest))))
