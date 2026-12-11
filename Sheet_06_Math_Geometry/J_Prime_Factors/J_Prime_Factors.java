/*
 * Problem: J. Prime Factors
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223338/problem/J
 * Language: Java 21
 */

import java.util.Scanner;
public class MAINN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                int count = 0;
                while (n % i == 0) {
                    count++;
                    n /= i;
                }
                System.out.print("(" + i + "^" + count + ")");
                if (n > 1) {
                    System.out.print("*");
                }
            }
        }
        if (n > 1) {
            System.out.print("(" + n + "^1)");
        }
    }
}
