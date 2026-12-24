    import java.util.*;
    public class Greatest{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the first number : ");
            int Number1 = sc.nextInt();
            System.out.println("Enter the second number : ");
            int Number2 = sc.nextInt();
            if(Number1 > Number2){
                System.out.println("The Greatest number is : " +  Number1);
            } else {
                System.out.println("The Greatest number is : " + Number2);
            }     
        }
    }