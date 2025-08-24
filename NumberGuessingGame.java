package Lec5;
import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        int secretNumber = random.nextInt(100) + 1; 
        Scanner scanner = new Scanner(System.in);
        int guess = 0;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I have selected a number between 1 and 100. Can you guess it?");

        while (guess != secretNumber) {
            System.out.print("Your guess: ");
            guess = scanner.nextInt();

            if (guess > secretNumber) {
                System.out.println("Your number is higher than the secret number.");
            } else if (guess < secretNumber) {
                System.out.println("Your number is lower than the secret number.");
            } else {
                System.out.println("Congratulations! You guessed correctly!");
            }
        }

        scanner.close();
    }
}

