import java.util.*;
public class countAllDigits{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = sc.nextInt();
        int count = (n==0)?1:0;
        while(n!=0){
            n = n/10;
            count = count+1;
        }
        System.out.println("The digits in the numbers are : " + count);
    }
}