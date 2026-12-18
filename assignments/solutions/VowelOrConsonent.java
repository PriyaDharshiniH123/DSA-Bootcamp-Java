import java.util.*;
public class VowelOrConsonent{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character to ckeck whether it is a vowel or a consonent : ");
        char letter = sc.next().charAt(0);
        if(letter == 'a'|| letter == 'A'|| letter  == 'e'|| letter == 'E'|| letter == 'i'||letter == 'I' || letter == 'o' || letter == 'O'||letter == 'u'|| letter == 'U'){
            System.out.println("Vowel");
        }
        else{
            System.out.println("Consonent");
        }
    }
}