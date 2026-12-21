/*
 * Problem: S. Array Average
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/S
 * Language: Java 21
 */
import java.util.Scanner;
public class MAIN{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.printf("%.6f",n == 0 ? 0 : (double)average(0,arr)/n);
    }

    static long average(int i, int[] arr) {
        if ( i == arr.length){
            return 0;
        }
        return (arr[i] + average(i+1, arr));
    }
}
