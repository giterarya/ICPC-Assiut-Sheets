/*
 * Problem: E. Base Converssion
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/E
 * Language: Java 21
 */
import java.util.Scanner;
public class MAINN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            binnary(n);
            System.out.println();
        }
    }

    static void binnary(int n) {
        if ( n == 0){
            return;
        }
        binnary(n/2);
        System.out.print(n%2);
    }
}
