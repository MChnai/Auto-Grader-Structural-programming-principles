#include <iostream>
#include <set>
int main()
{
    int n;
    if (!(std::cin >> n))
        return 1;
    std::set<long long> s;
    for (int i = 0; i < n; i++)
    {
        long long x;
        std::cin >> x;
        s.insert(x);
    }
    std::cout << s.size() << "\n";
}
