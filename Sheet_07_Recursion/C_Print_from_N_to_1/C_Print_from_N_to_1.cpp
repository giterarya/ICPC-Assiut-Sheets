/*
 * Problem: C. Print from N to 1
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/C
 * Language: C++23 (GCC 14-64, msys2)
 */
#include <iostream>
using namespace std;
void print(int n){
    if(n == 0) return;
    cout << n;
    if(n != 1) cout << ' ';
    print(n - 1);
}
int main()
{
   int n; cin >> n;
   print(n);
   return 0;
   
}