/*
 * Problem: B. Print from 1 to N
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/B
 * Language: Java 21
 */
import java.util.Scanner;
public class MAINN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        sumup(1,n);
    }

    static void sumup(int current ,int n) {
        if ( current > n  ) {
            return;
        }
        System.out.println(current);
        sumup(current+1,n);

    }
}