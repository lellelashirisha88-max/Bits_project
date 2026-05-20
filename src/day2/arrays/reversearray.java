package javaDSA.src.day2.arrays;

public class reversearray {
    public static void Reverse(int[] arr){
        int left = 0;
        int right = arr.length - ;
        while(left <= right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}
