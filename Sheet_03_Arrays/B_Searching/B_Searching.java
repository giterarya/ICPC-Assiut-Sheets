/*
 * Problem: B. Searching
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/B
 * Language: Java 21
 */
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int count = 0;
        for ( int i = 0 ; i < arr.length ; i++){
            arr[i] = sc.nextInt();
        }
        int search = sc.nextInt();
        for ( int i = 0 ; i < arr.length ; i++){
            if( arr[i] == search){
                System.out.print(i);
                count++;
                break;
            }
        }
        if ( count == 0){
            System.out.println(-1);
        }

    }
}