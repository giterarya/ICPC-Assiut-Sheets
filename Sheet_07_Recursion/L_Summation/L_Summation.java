/*
 * Problem: L. Problem
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/L
 * Language: Java 21
 */
import java.util.Scanner;
public class MAINN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print(sumup(0,0,arr));
    }

    static long sumup(int i, long sum, long[] arr) {
        if ( i == arr.length) {
            return sum ;
        }
        return sumup(i + 1, sum + arr[i], arr);
    }
}
