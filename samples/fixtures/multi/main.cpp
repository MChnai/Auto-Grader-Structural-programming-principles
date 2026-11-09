#include <iostream>
#include <vector>
#include "helper.hpp"
int main(){int n;std::cin>>n;std::vector<long long>a(n);for(auto&x:a)std::cin>>x;std::cout<<count_unique(a)<<"\n";}
