/*
 * Problem: T. Matrix
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/T
 * Language: Java 21
 */
import java.util.Scanner;public class Main{    public static void main(String[] args) {        Scanner sc = new Scanner(System.in);        int n = sc.nextInt();        sc.close();        if(n==1){            System.out.print("0");            return;        }        if(n==2){            System.out.print("1");            return;        }        long fib1 = 0;        long fib2 = 1;        long current = 0;        for (int i = 3; i <=n ; i++) {            current = fib1 + fib2;            fib1 = fib2;            fib2 = current;        }        System.out.print(current);    }}