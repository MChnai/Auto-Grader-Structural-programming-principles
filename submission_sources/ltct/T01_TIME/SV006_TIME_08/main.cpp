#include <iostream>
int main(){
    long long n;
    if (!(std::cin >> n)) return 1;
    // Intentional student mistake: see README.md.
    std::cout << (n/3600)%24 << ":" << (n%3600)/60 << ":" << n%60 << "\n";
    return 0;
}
