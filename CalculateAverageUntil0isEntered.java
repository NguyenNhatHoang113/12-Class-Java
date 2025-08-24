package Lec5;
import java.util.Scanner;
public class CalculateAverageUntil0isEntered {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number;
        int sum = 0;
        int count = 0;

        System.out.println(" Enter numbers to calculate the average (enter 0 to stop):");

        while (true) {
            System.out.print("Enter a number (enter 0 to stop): ");

            while (!scanner.hasNextInt()) {
                System.out.print("️ Invalid input. Please enter a number: ");
                scanner.next(); 
            }

            number = scanner.nextInt();

            if (number == 0) {
                break;
            }

            sum += number;
            count++;
        }

        if (count == 0) {
            System.out.println("️ No numbers were entered. Cannot calculate average.");
        } else {
            double average = (double) sum / count;
            System.out.println(" The average is: " + average);
        }

        scanner.close();
    }
}
