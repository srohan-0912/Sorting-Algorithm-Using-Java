//TIME COMPLEXITY: O(n^2)  ->  Average, Worst
        //  O(n)  -> Best case (when array is already sorted,it will stop after first pass)
//SPACE COMPLEXITY: O(1)

import java.util.Arrays;
public class bubbleSort {
    public static void main(String[] args) {
        int[] arr={7,6,8,9,10,34,5,6,4};
        
        System.out.println(Arrays.toString(sort(arr)));
    }

    public static int[]  sort(int[] arr){
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j] > arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        return arr;
    }
}
