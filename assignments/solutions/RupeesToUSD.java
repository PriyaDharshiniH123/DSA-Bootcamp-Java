import java.util.*;
public class RupeesToUSD{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the currenrcy in rupees : ");
        double INR = sc.nextDouble();
        double Usd = INR/92.21;
        System.out.println("The conversion of rupees " + INR + " to USD is : " + Usd);
    }
}