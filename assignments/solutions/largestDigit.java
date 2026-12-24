import java.util.*;
public class LargestDigit{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n =sc.nextInt();
        int greater = 0;
        while(n!=0){
            int sep = n%10;
            if(sep>greater){
                greater = sep;
            }
            n =n/10;
        }
        System.out.println("The greatest digit in the number is : " + greater);
    }
}