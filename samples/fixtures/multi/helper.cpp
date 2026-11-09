#include "helper.hpp"
#include <set>
int count_unique(std::vector<long long>a){return std::set<long long>(a.begin(),a.end()).size();}
