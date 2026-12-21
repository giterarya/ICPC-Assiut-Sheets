/*
 * Problem: U. Knapsack
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/U
 * Language: Java 21
 */

import java.util.Scanner;

public class Main {

    static int knapsack(int i, int W, int[] wt, int[] val, int n) {

        
        if (i == n) {
            return 0;
        }


        int exclude = knapsack(i + 1, W, wt, val, n);

        int include = 0;

        if (wt[i] <= W) {
            include = val[i] +
                      knapsack(i + 1, W - wt[i], wt, val, n);
        }


        return Math.max(include, exclude);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int W = sc.nextInt();

        int[] wt = new int[n];
        int[] val = new int[n];

        for (int i = 0; i < n; i++) {
            wt[i] = sc.nextInt();
            val[i] = sc.nextInt();
        }

        System.out.println(knapsack(0, W, wt, val, n));

        sc.close();
    }
}
