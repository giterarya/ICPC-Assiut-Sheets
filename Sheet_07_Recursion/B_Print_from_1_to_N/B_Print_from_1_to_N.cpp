/*
 * Problem: B. Problem
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/B
 * Language: C++23 (GCC 14-64, msys2)
 */
#include <iostream>
using namespace std;
void print(int n){
    if(n == 0) return;
    print(n - 1);
    cout << n << endl;
}
int main()
{
   int n; cin >> n;
   print(n);
   return 0;
   
}