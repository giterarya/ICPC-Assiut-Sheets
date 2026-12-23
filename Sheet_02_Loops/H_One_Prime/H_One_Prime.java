/*
 * Problem: H. One Prime
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/H
 * Language: Java 21
 */
import java.util.Scanner; public class Main{   public static void main(String[] args) {        Scanner sc = new Scanner(System.in);        long max = 0;        int num = sc.nextInt();        for ( int i = 1 ; i <= num ; i++){            long x = sc.nextLong();             if ( x > max){                max = x;            }else {                max = max;            }        }       System.out.print(max);    }}