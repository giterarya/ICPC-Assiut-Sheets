/*
 * Problem: M. Problem
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/M
 * Language: Java 21
 */

import java.util.Scanner;

public class MAINN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(summation(n - 1, 0, m, arr));
    }

    static long summation(int n, long sum, int m, int[] arr) {
        if (n == arr.length - m - 1) {
            return sum;
        }

        return summation(n - 1, sum + arr[n], m, arr);
    }
}
