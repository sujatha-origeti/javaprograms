import java.util.Random;
import java.util.Scanner;

public class GuessGameLevel2 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        
        char playAgain;

        do {
            int number = random.nextInt(100) + 1;
            int guess;
            int attempts = 0;
            int maxAttempts = 5;

            System.out.println("\nGuess a number between 1 and 100");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println("Correct! You won in " + attempts + " attempts.");
                    break;
                } 
                else if (guess > number) {
                    System.out.println("Too high!");
                } 
                else {
                    System.out.println("Too low!");
                }

                // Hint system
                if (Math.abs(guess - number) <= 5) {
                    System.out.println("**Very close!**");
                } else {
                    System.out.println("*Far away!*");
                }
            }

            if (attempts == maxAttempts) {
                System.out.println("Game Over! The number was: " + number);
            }

            System.out.print("Do you want to play again? (y/n): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'y' || playAgain == 'Y');

        sc.close();
        System.out.println("Thanks for playing!");
    }
}