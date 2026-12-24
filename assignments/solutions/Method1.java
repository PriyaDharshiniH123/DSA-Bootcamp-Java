import java.util.*;
public class Method1{
    static void findMaximum(int a,int b,int c){
        if(a >b &&a > c){
            System.out.println("The maximum number is : " + a);
        }
        else if(b > c){
            System.out.println("The maximum number is :  " + b);

        }
        else{
            System.out.println("The maximum number is : " + c);
        }

    }
    static void findMinimum(int a,int b, int c){
        if(a<b && a<c){
            System.out.println("The minimum number is : " + a);
        }
        else if(b<c){
            System.out.println("The minimum number is : " + b);
        }
        else{
            System.out.println("The minimum number is : " + c);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        findMaximum(a,b,c);
        findMinimum(a,b,c);
    }

}