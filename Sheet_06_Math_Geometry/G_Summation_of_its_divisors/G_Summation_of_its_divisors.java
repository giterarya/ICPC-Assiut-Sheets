/*
 * Problem: G. Problem
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223338/problem/G
 * Language: Java 21
 */
 import java.util.Scanner; public class Main {    public static void main(String[] args) {        Scanner sc = new Scanner(System.in);        long num = sc.nextLong();         System.out.println(isPrime(num) ? "YES" : "NO");    }     static boolean isPrime(long num) {        if (num <= 1) {            return false;        }         if (num == 2) {            return true;        }         if (num % 2 == 0) {            return false;        }         for (long i = 3; i <= num / i; i += 2) {            if (num % i == 0) {                return false;            }        }         return true;    }}