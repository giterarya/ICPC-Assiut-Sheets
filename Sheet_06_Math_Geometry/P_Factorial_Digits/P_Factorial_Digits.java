/*
 * Problem: P. Problem
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223338/problem/P
 * Language: Java 21
 */

import java.util.Scanner;
public class MAINN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        double digit = 0 ;
        for (int i = 2; i <= n; i++) {
            digit = digit + Math.log10(i);
        }
        long RESULT = (long)Math.floor(digit) + 1 ;
        System.out.println("Number of digits of "+n+"! is "+ RESULT);
    }
}