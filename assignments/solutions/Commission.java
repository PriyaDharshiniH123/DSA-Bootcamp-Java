import java.util.*;
public class Commission{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the sales amount : ");
        double salesAmount = sc.nextDouble();
        System.out.println("Enter the commission amount : ");
        double commissionAmount = sc.nextDouble();
        double commissionPercentage = (commissionAmount/salesAmount)*100;
        System.out.printf("The commission percentage is : %.2f%%" , commissionPercentage);
    }
}