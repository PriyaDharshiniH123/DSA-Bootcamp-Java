import java.util.*;
public class sumOfArray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements : ");
        int n =sc.nextInt();
        int arr[] = new int[n];
        int sum = 0;
        for(int i=0; i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int j=0; j<arr.length; j++){
            sum = sum+arr[j];
        }
        System.out.println("The sum of the elements in the array are : "+sum);
    }
}