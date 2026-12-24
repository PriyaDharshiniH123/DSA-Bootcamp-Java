import java.util.*;
public class countUntil0{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int count = 0;
        while(true){
            int n = sc.nextInt();
            if(n==0){
                break;
            } else {
                count =count+1;
            }
        }
        System.out.println("The count on the integers entered are : " + count);

    }
}