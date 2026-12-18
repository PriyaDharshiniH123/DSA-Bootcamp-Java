import java.util.*;
public class Discount{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the original amount : ");
        double OriginalPrice = sc.nextDouble();
        System.out.println("Enter the discount precentage : ");
        double DiscountPercentage = sc.nextDouble();
        double Discount = (OriginalPrice*DiscountPercentage)/100;
        double FinalAmount = OriginalPrice - Discount;
        System.out.printf("The Discount is : %.2f%n" , Discount);
        System.out.printf("The Final price is : %.2f%n" , FinalAmount);
    }
}