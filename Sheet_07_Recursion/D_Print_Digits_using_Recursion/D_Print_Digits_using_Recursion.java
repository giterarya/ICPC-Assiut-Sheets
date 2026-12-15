/*
 * Problem: D. Print Digits using Recursion
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/D
 * Language: Java 21
 */
import java.util.Scanner;
public class MAINN {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        while (t-- > 0) {
            int n = input.nextInt();
            if ( n == 0 ){
                System.out.println(0);
            }else {
                sumdown(n);
                System.out.println();
            }
        }
    }

    static void sumdown(int n) {
        if ( n < 10 ) {
            System.out.print(n+" ");
            return;
        }
        sumdown(n/10);
        System.out.print(n%10+" ");
    }

}