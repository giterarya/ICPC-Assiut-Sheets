/*
 * Problem: N. Sum of a Matrix
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/N
 * Language: Java 21
 */
import java.util.Scanner;
public class MAINN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c =  sc.nextInt();
        int[][] a = new int[r][c];
        int[][] b = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                b[i][j] = sc.nextInt();
            }
        }
       SUMMATRIX(0,0,r,c,a,b);
    }

    static void SUMMATRIX(int i, int j,int r,int c,int[][] a,int[][] b) {
        if (i == r) {
            return;

        }
        System.out.print(a[i][j] + b[i][j]);
        if (j == c - 1){
            System.out.println();
            SUMMATRIX(i+1,0,r,c,a,b);
        }else{
            System.out.print(" ");
            SUMMATRIX(i,j+1,r,c,a,b);
        }
    }
}