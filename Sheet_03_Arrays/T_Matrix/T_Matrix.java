/*
 * Problem: T. Problem
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/T
 * Language: Java 21
 */
import java.util.Arrays;import java.util.Scanner;public class Main {    public static void main(String[] args) {        Scanner sc = new Scanner(System.in);        int n = sc.nextInt();        int[] arr = new int[n];        int[] arr1 = new int[n];        for (  int i = 0 ; i < n ; i++)  arr[i] = sc.nextInt();        for (  int i = 0 ; i < n ; i++)  arr1[i] = sc.nextInt();        Arrays.sort(arr);        Arrays.sort(arr1);        boolean ispermu = true;        for ( int i = 0 ; i < n ; i++){            if ( arr[i] != arr1[i]){                ispermu = false;                break;            }        }        if (ispermu){            System.out.println("yes");        }else{            System.out.println("no");        }     }}