//TIME COMPLEXITY: O(n^2)  -> Best, Average, Worst
//SPACE COMPLEXITY: O(1)

import java.util.*;

public class selectionSort {
    public static void main(String[] args) {
        int[] arr = { 64, 54, 32, 11, 45, 87 };
        sort(arr);
    }

    public static void sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
        System.out.println("After Sorting:" + Arrays.toString((arr)));
    }
}