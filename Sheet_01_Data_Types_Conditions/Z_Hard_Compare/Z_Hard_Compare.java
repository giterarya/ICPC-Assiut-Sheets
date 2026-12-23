/*
 * Problem: Z. Hard Compare
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/Z
 * Language: Java 21
 */
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long A = in.nextLong();
        long B = in.nextLong();
        long C = in.nextLong();
        long D = in.nextLong();
        double left = B * Math.log(A);
        double right = D * Math.log(C);
        if (left > right) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
