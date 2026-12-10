/*
 * Problem: P. Factorial Digits
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223338/problem/P
 * Language: Java 21
 */
import java.io.BufferedReader;import java.io.IOException;import java.io.InputStreamReader;import java.util.StringTokenizer; public class MAINN {    public static void main(String[] args) throws IOException {        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));        String line = br.readLine();        while(line != null && line.trim().isEmpty()){            line = br.readLine();        }        if(line == null){            return;        }        StringTokenizer st = new StringTokenizer(line);        String n = st.nextToken();        long x = Long.parseLong(st.nextToken());                long remainder = 0;        for (int i = 0; i < n.length(); i++) {            int digit = n.charAt(i) - '0';            remainder = (remainder * 10 + digit) % x;        }        System.out.println(remainder == 0 ? "YES" : "NO");    }}