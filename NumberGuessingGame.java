import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int secretNumber = random.nextInt(100) + 1;
        int attempts = 0;
        boolean guessedCorrectly = false;
        
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("Can you guess it? (Enter a number between 1 and 100)");
        
        while (!guessedCorrectly) {
            System.out.print("Your guess: ");
            if (scanner.hasNextInt()) {
                int guess = scanner.nextInt();
                attempts++;
                
                if (guess < 1 || guess > 100) {
                    System.out.println("Please enter a number between 1 and 100. Try again!"); 
                    attempts--;
                    continue;
                }
                if (guess == secretNumber) {
                    guessedCorrectly = true;
                    System.out.println("Congratulations! You guessed it in " + attempts + " attempts!");
                    System.out.println("The number was: " + secretNumber);
                } else if (guess < secretNumber) {
                    System.out.println("Low! Try a higher number.");
                } else {
                    System.out.println("High! Try a lower number.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid integer.");
                scanner.next();
            }
        }

        System.out.println("Thanks for playing! Want to play again? (yes/no)");
        String playAgain = scanner.next();
        if (playAgain.equalsIgnoreCase("yes")) {
            main(args);
        } else {
            System.out.println("Goodbye!");
        }
        scanner.close();
    }
}