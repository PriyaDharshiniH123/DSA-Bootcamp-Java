import java.util.*;
public class PalindromeString{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String to check whether it is a palindrome or not : ");
        String name = sc.nextLine();
        StringBuilder sb = new StringBuilder(name);
        String result = sb.reverse().toString();
        if(name.equals(result)){
            System.out.println("Yes the string "+ name + " is a palindrome.");
        } else{
            System.out.println("No the string" + name + "is not a palindrome");
        }
    }
}