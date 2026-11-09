#include <iostream>
int main(){
    long long n;
    if (!(std::cin >> n)) return 1;
    // Intentional student mistake: see README.md.
    std::cout << n/3600 << ":" << (n%3600)/60 << ":" << n << "\n";
    return 0;
}
