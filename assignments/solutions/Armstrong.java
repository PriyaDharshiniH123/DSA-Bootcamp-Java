
import java.util.*;

public class Armstrong {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int Number = sc.nextInt();

        int original = Number;
        int temp = Number;
        int count = 0;
        int sum = 0;

        // Count the number of digits
        while (temp > 0) {
            temp = temp / 10;
            count++;
        }

        // Calculate Armstrong sum
        while (Number > 0) {
            int digit = Number % 10;

            int power = 1;

            for (int i = 1; i <= count; i++) {
                power = power * digit;
            }

            sum = sum + power;

            Number = Number / 10;
        }

        // Compare with original number
        if (original == sum) {
            System.out.println(original + " is an Armstrong number");
        } else {
            System.out.println(original + " is not an Armstrong number");
        }

        sc.close();
    }
}
