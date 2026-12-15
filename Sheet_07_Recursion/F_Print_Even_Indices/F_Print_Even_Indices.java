/*
 * Problem: F. Print Even Indices
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/F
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
        evenindices(n - 1,arr);

    }

    static void evenindices(int indice,int[] n) {
        if (indice < 0){
            return;
        }
        if (indice % 2 == 0){
            System.out.print( n[indice]+" ");
        }
        evenindices(indice - 1, n);

    }
}
