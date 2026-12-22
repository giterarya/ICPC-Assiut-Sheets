/*
 * Problem: Z. Left Max
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/Z
 * Language: Java 21
 */
import java.util.Scanner;

public class Main {

    static void leftMax(int[] arr, int i, int max) {

        if (i == arr.length) {
            return;
        }

        max = Math.max(max, arr[i]);

        System.out.print(max + " ");

        leftMax(arr, i + 1, max);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        leftMax(arr, 0, arr[0]);
    }
}