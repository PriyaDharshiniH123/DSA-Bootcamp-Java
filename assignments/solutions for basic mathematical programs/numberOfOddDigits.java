import java.util.*;
public class numberOfOddDigits{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        int count = 0;
        while(n!=0){
            int sep = n%10;
            if(sep%2!=0){
                count+=1;
            }
            n =n/10;
        }
        System.out.println(count);
    }
}