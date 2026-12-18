import java.util.*;
public class ElectricityBill{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the units consumed to find the electricity bill : ");
        double Units = sc.nextDouble();
        if(Units >=0 && Units<=100){
            System.out.println("The bill amount is : " + (Units*1.50));
        }
        else if(Units>=101 && Units<=200){
            System.out.println("The bill amount is : " + (400 + (Units-100) * 2.50));
        }
        else if(Units>=201 && Units<=300){
            System.out.println("The bill amount is : " + (400 + (Units-200) * 4.00));
        }
        else if(Units>300){
            System.out.println("The billamount is : " + (800 + (Units-300) *6.00));
        }
        else{
            System.out.println("Invalid units.");
        }
    }
}
