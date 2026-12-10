/*
 * Problem: A. Summation
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/A
 * Language: Java 21
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int n = scanner.nextInt();
    
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += scanner.nextLong();
        }
        
        System.out.println(Math.abs(sum));
        
    }
}