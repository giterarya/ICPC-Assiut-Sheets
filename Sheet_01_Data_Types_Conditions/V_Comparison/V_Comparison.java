/*
 * Problem: V. Problem
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/V
 * Language: Java 21
 */
import java.security.KeyStore;
import java.util.Scanner;
public class datatype {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        char op = sc.next().charAt(0);
        int B = sc.nextInt();

        switch (op) {
            case '>' -> {
                if ((A > B)) {
                    System.out.println("Right");
                } else {
                    System.out.println("Wrong");
                }
            }
            case '<' -> {
                if ((A < B)) {
                    System.out.println("Right");
                } else {
                    System.out.println("Wrong");
                }
            }
            case '=' -> {
                if ((A == B)) {
                    System.out.println("Right");
                } else {
                    System.out.println("Wrong");
                }
            }
        }
    }
}