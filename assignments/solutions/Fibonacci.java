import java.util.*;
public class Fibonacci{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number of terms : ");
        int Number = sc.nextInt();
        int first = 0;
        int second = 1;
        for(int i=0;i<=Number;i++){
            System.out.println(first);
            int result = first+second;
            first = second;
            second = result;
        }
    }
}