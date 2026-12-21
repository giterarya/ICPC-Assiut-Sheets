/*
 * Problem: T. Combination
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/T
 * Language: Java 21
 */

import java.util.Scanner;

public class Main {

    static int nCr(int n, int r) {

        if (r == 0 || n == r) {
            return 1;
        }

        if (r > n) {
            return 0;
        }

        return nCr(n - 1, r - 1) + nCr(n - 1, r);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int r = sc.nextInt();

        System.out.println(nCr(n, r));

        sc.close();
    }
}
