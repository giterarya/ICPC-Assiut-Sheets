/*
 * Problem: Q. Coordinates of a Point
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/Q
 * Language: Java 21
 */
import java.util.Scanner;

public class datatype {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double A = sc.nextDouble();
        double B = sc.nextDouble();

        if ( A > 0 && B > 0){
            System.out.println("Q1");
        }else if ( A < 0 && B > 0 ){
            System.out.println("Q2");
        }else if ( A < 0 && B <0){
            System.out.println("Q3");
        }else if ( A > 0 && B < 0 ){
            System.out.println("Q4");
        }else if ( A == 0 && B == 0){
            System.out.println("Origem");
        }else if ( A > 0 && B == 0 ){
            System.out.println("Eixo X");
        } else if ( A < 0 && B == 0 ) {
            System.out.println("Eixo X");
        } else if ( A == 0 && B > 0 ){
            System.out.println("Eixo Y");
        }else if ( A == 0 && B < 0 ){
            System.out.println("Eixo Y");
        }
    }
}