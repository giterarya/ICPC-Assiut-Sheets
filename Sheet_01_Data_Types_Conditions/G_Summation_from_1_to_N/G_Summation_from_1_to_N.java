/*
 * Problem: G. Summation from 1 to N
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/G
 * Language: Java 21
 */
import java.util.Scanner;
public class Main {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long sum = n * (n +1)/ 2;
         System.out.println(sum);
    }
}