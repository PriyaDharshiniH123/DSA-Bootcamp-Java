import java.util.*;
public class PalindromeInteger{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check whether it is a plaindrome or not : ");
        int Number = sc.nextInt();
        int reverse =0;
        int original =Number;
        while(Number>0){
            int digit = Number%10;
            reverse = reverse*10+digit;
            Number = Number/10;
        }
        if(original==reverse){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not a palindrome");
        }

    }
}