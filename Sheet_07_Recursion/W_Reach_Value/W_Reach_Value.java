/*
 * Problem: W. Reach Value
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/W
 * Language: Java 21
 */
import java.util.Scanner;

public class MAIN {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        for (int i = 0; i < n; i++) {
            long x = input.nextLong();

            if (checking(1, x)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

    static boolean checking(long sum, long x) {

        if (sum == x) {
            return true;
        }

        if (sum > x / 10) {
            return false;
        }

        return checking(sum * 10, x)
                || checking(sum * 20, x);
    }
}