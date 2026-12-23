/*
 * Problem: W. Shape3
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/W
 * Language: Java 21
 */
import java.util.Scanner; public class Main{    public static void main(String[] args) {        Scanner sc = new Scanner(System.in);        int n = sc.nextInt();         for ( int i = 1 ; i <= 12 ; i++){            System.out.println(n + " * " + i + " = " + i*n);        }    }}