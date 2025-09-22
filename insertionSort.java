// Best Case:O(n) Already sorted array
// Average Case,worst case:O(n^2)
// Space Complexity:O(1)
import java.util.Arrays;
public class insertionSort {
    public static void main(String[] args) {
        int[] arr={1,5,6,78,54,3,2,1,7};
        System.out.println(Arrays.toString(sort(arr))); 
    }
    public static int[] sort(int[] arr){
        for(int i=1;i<arr.length;i++){
            int key=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
        return arr;
    }
}
