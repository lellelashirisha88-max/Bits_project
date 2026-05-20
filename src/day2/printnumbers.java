package javaDSA.src.day2;

import java.util.Scanner;

public class printnumbers {
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
        for(int i =1;i<=n;i++){
             System.out.println(i+ " ");
        }
        System.out.println();
        sc.close();
    }
}
