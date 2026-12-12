/*
 * Problem: T. Sort Numbers
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/T
 * Language: Java 21
 */
import java.util.Scanner;

public class datatype {
    public static void main(String[] args){
        Scanner SC = new Scanner(System.in);
        long A = SC.nextLong();
        long B = SC.nextLong();
        long C = SC.nextLong();

        long G = Math.max(A,Math.max(B,C));
        long L = Math.min(A,Math.min(B,C));
        long M = (A + B + C) - G - L ;
        System.out.println(L);
        System.out.println(M);
        System.out.println(G);
        System.out.println();
        System.out.println(A);
        System.out.println(B);
        System.out.println(C);
    }
}