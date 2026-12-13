/*
 * Problem: H. Two numbers
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/H
 * Language: Java 21
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        double div = (double) a / b ;
        int fvar = (int) Math.floor(div);
        int cval = (int) Math.ceil(div);
        int rval = (int) Math.round(div);
        System.out.println("floor " + a + " / " + b + " = " + fvar);
        System.out.println("ceil " + a + " / " + b + " = " + cval);
        System.out.println("round " + a + " / " + b + " = " + rval);

    }
}