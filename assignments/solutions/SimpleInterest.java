import java.util.*;
class SimpleInterest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the pricipal : ");
        int Principal= sc.nextInt();
        System.out.println("Enter the time : ");
        int time = sc.nextInt();
        System.out.println("Enter the rate : ");
        int rate = sc.nextInt();
        int results = (Principal*time*rate)/100;
        System.out.println("The simple interest is: "+results);

    }
}