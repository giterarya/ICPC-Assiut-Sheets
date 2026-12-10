/*
 * Problem: D. Positions in array
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/D
 * Language: Java 21
 */
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int [] arr = new int[num];
        for ( int i = 0 ; i < arr.length; i++){
            arr[i] = sc.nextInt();
            if ( arr[i] <= 10){
                System.out.println("A" + "[" + i + "]" + " = " + arr[i]);
            }
        }
    }
}