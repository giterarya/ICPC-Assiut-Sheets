/*
 * Problem: H. Inverted Pyramid
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/H
 * Language: Java 21
 */

import java.util.Scanner;

public class MAINN {

    static void printChars(int count, char ch) {
        if (count <= 0)
            return;

        System.out.print(ch);
        printChars(count - 1, ch);
    }

    static void printPyramid(int current, int n) {
        if (current > n)
            return;
        printChars( current - 1, ' ');
        printChars(2 *(n-current) + 1, '*');

        System.out.println();

        printPyramid(current + 1, n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        printPyramid(1, n);
    }
}
