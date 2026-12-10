/*
 * Problem: C. Replacement
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/C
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
             if ( arr[i] > 0 ){
                 System.out.print(1+" ");
             }else if ( arr[i] < 0 ){
                 System.out.print(2+" ");
             }else{
                 System.out.print(0+" ");
             }
        }
    }
}
