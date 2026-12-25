import java.util.*;
public class countOnOdd{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array : ");
        int n = sc.nextInt();
        int count = 0;
        int[] arr = new int[n];
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
            if(arr[i]%2!=0){
                count = count+1;
            }
        }
        System.out.println("The count on the odd numbers in the array are : " + count);
    }
}