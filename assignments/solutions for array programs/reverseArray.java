import java.util.*;
public class reverseArray{
    public static void main(String[] args){
        int[] arr = new int[] {1, 2, 3};
        int len = arr.length;
        for(int i=(len)-1; i>=0; i--){
            System.out.print(arr[i] + " ");
        }
    }
}