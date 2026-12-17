/*
 * Problem: B. Print from 1 to N
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223339/problem/B
 * Language: Java 21
 */
import java.util.Scanner;public class MAINN {    public static void main(String[] args) {        Scanner input = new Scanner(System.in);        int n = input.nextInt();        sumdown(n);        System.out.print("1");    }     static void sumdown(int n) {        if ( n == 1 ) {            return;        }        System.out.print(n+" ");        sumdown(n-1);     }}