/*
 * Problem: P. Log2
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/P
 * Language: Java 21
 */

import java.util.Scanner;

public class Main {

    static long solve(long i, long n) {

        if (Math.pow(2, i) > n) {
            return i - 1;
        }

        return solve(i + 1, n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();

        System.out.println(solve(0, n));
    }
}
