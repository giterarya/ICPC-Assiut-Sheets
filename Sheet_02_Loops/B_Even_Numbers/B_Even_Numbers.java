/*
 * Problem: B. Even Numbers
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/B
 * Language: Java 21
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 1;
        int num = sc.nextInt();
        for (i = 1 ; i <= num ; i++){
            if ( num == 1 ){
                System.out.print("-1");
                break;
            } else if ( i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}