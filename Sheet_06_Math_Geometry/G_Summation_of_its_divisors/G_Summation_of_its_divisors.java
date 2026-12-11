/*
 * Problem: G. Summation of its divisors
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223338/problem/G
 * Language: Java 21
 */
import java.util.Scanner; public class Main {    public static void main(String[] args) {        Scanner scanner = new Scanner(System.in);        long l = scanner.nextLong();        long r = scanner.nextLong();        long m = scanner.nextLong();         long ans = 1 % m;        for (long i = l; i <= r; i++) {            ans = (ans * (i % m)) % m;        }         System.out.println(ans);        scanner.close();    }}