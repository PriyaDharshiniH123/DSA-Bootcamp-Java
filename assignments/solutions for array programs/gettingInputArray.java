import java.util.*;
public class gettingInputArray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<arr.length; i++){
            System.out.print("Enter the array element " + i + ": ");
            arr[i] = sc.nextInt();
        }
        for(int j=0; j<arr.length; j++){
            System.out.print(arr[j] + " ");
        }
    }
}