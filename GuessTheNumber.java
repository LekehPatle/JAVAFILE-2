
import java.util.Scanner;
import java.util.Random;

public class GuessTheNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numberToGuess = rand.nextInt(100) + 1; // random number 1 to 100
        int userGuess = 0;
        int attempts = 0;
        int maxAttempts = 7; // limit attempts

        System.out.println("Welcome to Guess the Number Game!");
        System.out.println("I have chosen a number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts to guess it.\n");

        // loop until user guesses correctly or attempts end
        while (userGuess != numberToGuess && attempts < maxAttempts) {
            System.out.print("Enter your guess: ");
            userGuess = sc.nextInt();
            attempts++;

            if (userGuess == numberToGuess) {
                System.out.println("🎉 Congratulations! You guessed the number in " + attempts + " attempts.");
                break;
            } else if (userGuess < numberToGuess) {
                System.out.println("Too low! Try again.\n");
            } else {
                System.out.println("Too high! Try again.\n");
            }
        }

        // if max attempts over
        if (attempts == maxAttempts && userGuess != numberToGuess) {
            System.out.println("Sorry! You are out of attempts.");
            System.out.println("The number was: " + numberToGuess);
        }

        sc.close();
    }
}