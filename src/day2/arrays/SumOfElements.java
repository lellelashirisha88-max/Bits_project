package javaDSA.src.day2.arrays;

import java.util.Scanner;

public class SumOfElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0;i<arr.length;i++){
            System.err.println("insert the element at position" + i);
            arr[1] = sc.nextInt()
        }
        int sum = 0;

        for(int i = 0;i<size;i++){
            sum = sum + arr[i];
        }
    }
    
}

