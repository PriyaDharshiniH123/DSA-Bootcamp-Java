import java.util.*;

public class sortedArray {
    public static void main(String[] args) {

        int[] arr = new int[4];
        arr[0] = 3;
        arr[1] = 4;
        arr[2] = 2;
        arr[3] = 5;

        boolean isSorted = true;

        for(int i = 0; i < arr.length - 1; i++) {
            if(arr[i] > arr[i + 1]) {
                isSorted = false;
                break;
            }
        } // Close the for loop here

        if(isSorted) {
            System.out.println("Array is sorted.");
        } else {
            System.out.println("Array is not sorted.");
        }
    }
}