/*
 * Problem: D. Print Digits using Recursion
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/D
 * Language: C++20 (GCC 13-64)
 */
#include <iostream>
using namespace std;

void printDigits (int n)
{
    if (n == 0) return;

    printDigits (n / 10);
    cout << n % 10 << ' ';
}

int main ()
{
    int t; cin >> t;
    while (t--)
    {
        int n;
        cin >> n;
        if (n == 0) {
            cout << 0;
        }
        else {
            printDigits (n);
        }
        cout << endl;
    }

    return 0;
}