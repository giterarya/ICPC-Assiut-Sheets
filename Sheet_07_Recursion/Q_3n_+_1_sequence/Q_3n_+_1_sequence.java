/*
 * Problem: Q. 3n + 1 sequence
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/Q
 * Language: Java 21
 */
import java.util.Scanner;
public class MAINN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print(sequence(n));
    }

    static long sequence(int n) {
        if (n == 1){
            return 1;
        }
        if (n % 2 == 0 ){
            return 1 + sequence(n / 2);
        }else{
            return 1 + sequence(3 * n + 1);
        }
    }
}