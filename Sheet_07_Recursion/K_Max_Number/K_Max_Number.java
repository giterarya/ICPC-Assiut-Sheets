/*
 * Problem: K. Max Number
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/K
 * Language: Java 21
 */
import java.util.Scanner;

public class MAINN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print(maxnum(1, arr[0], arr));
    }

    static int maxnum(int i, int max, int[] arr) {
        if (i == arr.length) {
            return max;
        }

        if (arr[i] > max) {
            max = arr[i];
        }

        return maxnum(i + 1, max, arr);
    }
}