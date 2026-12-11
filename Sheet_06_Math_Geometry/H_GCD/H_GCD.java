/*
 * Problem: H. GCD
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223338/problem/H
 * Language: Java 21
 */
import java.util.Scanner;
public class MAINN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long m = sc.nextLong();
        long a = n;
        long b = m;
        while ( b != 0 ){
            long temp = b;
            b = a % b;
            a = temp;
        }
        long lcm = ( n / a )*m;
        System.out.print(a+" "+lcm);
    }
}