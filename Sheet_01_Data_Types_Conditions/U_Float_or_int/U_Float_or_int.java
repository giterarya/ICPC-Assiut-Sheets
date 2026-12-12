/*
 * Problem: U. Float or int
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/U
 * Language: Java 21
 */
import java.util.Scanner;

public class datatype {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         double num = sc.nextDouble();

         int intpart = (int) num;
         double decipart = num - intpart;

         if ( decipart == 0 ){
             System.out.println("int " +intpart);
         }else{
             System.out.println("float " +intpart+ " "+ decipart);
         }
    }
}