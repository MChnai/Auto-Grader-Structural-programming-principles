#include <vector>
#include <cstring>
int main(){std::vector<char*> chunks;while(true){char* p=new char[1048576];std::memset(p,1,1048576);chunks.push_back(p);}}
