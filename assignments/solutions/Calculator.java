import java.util.*;
public class Calculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number : ");
        double Number1 = sc.nextDouble();
        System.out.println("Enter the second number : ");
        double Number2 = sc.nextDouble();
        System.out.println("Enter the operator : ");
        char Operator = sc.next().charAt(0);
        if(Operator == '+'){
            System.out.println("The output is : " + (Number1+Number2));
        } else if(Operator == '-'){
            System.out.println("The output is : " + (Number1-Number2));
        } else if(Operator == '*'){
            System.out.println("The output is : " + (Number1*Number2));
        }else if(Operator == '/'){
            if(Number2 != 0){
            System.out.println("The output is : " + (Number1/Number2));}
            else{
                System.out.println("Cannot be divided by zero.");
            }
        }else{
            System.out.println("Invalid Operator.");
        }
    }
}