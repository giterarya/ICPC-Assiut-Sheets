/*
 * Problem: F. Digits Summation
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/F
 * Language: Java 21
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long a = in.nextLong();
        long b = in.nextLong();
        long sum = a%10 + b%10 ;
        System.out.println(sum);
    }
}