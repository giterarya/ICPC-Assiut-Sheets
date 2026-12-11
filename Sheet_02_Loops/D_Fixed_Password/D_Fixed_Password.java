/*
 * Problem: D. Fixed Password
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/D
 * Language: Java 21
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {
            int password = sc.nextInt();

            if (password == 1999) {
                System.out.println("Correct");
                break;
            } else {
                System.out.println("Wrong");
            }
        }
    }
}