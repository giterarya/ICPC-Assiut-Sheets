/*
 * Problem: R. Palindrome Array
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/R
 * Language: Java 21
 */
import java.util.Scanner;
public class MAIN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        if(plaindrom(arr,0, n - 1)){
            System.out.print("YES");
        }else {
            System.out.print("NO");
        }
    }

    static boolean plaindrom(int[] arr,int l, int r) {
        if (l>=r){
            return true;
        }
        if ( arr[l] != arr[r]) {
            return false;
        }
        return plaindrom(arr,l+1,r-1);
    }
}