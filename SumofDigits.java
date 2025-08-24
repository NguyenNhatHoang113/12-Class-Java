package Lec5;
import java.util.Scanner;
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Invalid input. Please enter a positive integer.");
        } else {
            int sum = 0;
            int originalNumber = number;

            while (number > 0) {
                int digit = number % 10; 
                sum += digit;           
                number /= 10;            
            }

            System.out.println("The sum of the digits is: " + sum);
        }
    }
}

