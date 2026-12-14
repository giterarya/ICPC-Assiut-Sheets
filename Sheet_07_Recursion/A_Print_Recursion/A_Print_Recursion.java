/*
 * Problem: A. Print Recursion
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/A
 * Language: Java 21
 */
import java.util.Scanner;
public class MAINN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        print_function(n);
    }

    static void print_function(int n) {
        if ( n == 0 ) {
            return;
        }
        System.out.println("I love Recursion");
        print_function(n - 1);

    }
}