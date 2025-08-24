package Lec5;
import java.util.Random;
public class RollDoubles {
    public static void main(String[] args) {
        Random random = new Random();
        int rollCount = 0;
        int die1, die2;

        do {
            die1 = random.nextInt(6) + 1; 
            die2 = random.nextInt(6) + 1;
            rollCount++;
            System.out.println("Roll " + rollCount + ": " + die1 + " and " + die2);
        } while (die1 != die2);

        System.out.println("🎉 You rolled doubles after " + rollCount + " tries!");
    }
}
