/*
 * Problem: V. Creating Expression1
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/V
 * Language: Java 21
 */
import java.util.Scanner;

public class MAIN {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int x = input.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        if (checking(1, arr[0], arr, x)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    static boolean checking(int i, long sum, int[] arr, int x) {

        if (i == arr.length) {
            return sum == x;
        }

        return checking(i + 1, sum + arr[i], arr, x)
            || checking(i + 1, sum - arr[i], arr, x);
    }
}
