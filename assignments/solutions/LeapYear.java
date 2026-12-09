import java.util.*;
public class LeapYear{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Leap Year: ");
        int year = sc.nextInt();
        if(year % 4==0 && year%100!=0 || year%400==0){
            System.out.println(year + " is a Leap year");
        }else{
            System.out.println(year  + " isnot a Leap Year");
        }
    }
}