import java.util.*;
public class August{
    public static void main(String[] args){
        int count=0;
        int n = 1;
        while(n<=31){
            if(n%2==0){
            count+=1;
            }
            n++;
        }
        System.out.println("The count on the number of even days in august is : " + count);
    }
}

