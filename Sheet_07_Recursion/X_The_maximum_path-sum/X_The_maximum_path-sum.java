/*
 * Problem: X. The maximum path-sum
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/X
 * Language: Java 21
 */
import java.util.Scanner;

public class MAIN {

    static int n, m;
    static int[][] arr;

    static long solve(int i, int j) {

        if (i == n - 1 && j == m - 1) {
            return arr[i][j];
        }

        if (i == n - 1) {
            return arr[i][j] + solve(i, j + 1);
        }

        if (j == m - 1) {
            return arr[i][j] + solve(i + 1, j);
        }

        return arr[i][j] + Math.max(
            solve(i + 1, j),
            solve(i, j + 1)
        );
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        n = input.nextInt();
        m = input.nextInt();

        arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = input.nextInt();
            }
        }

        System.out.println(solve(0, 0));
    }
}