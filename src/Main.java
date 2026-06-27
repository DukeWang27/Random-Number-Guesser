import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); //creating scanner to get input
        Random random = new Random(); //creating a new class random to generate random numbers via the class method

        int randomNumber = random.nextInt(100) + 1; //creates the range where a random number is assigned to our variable between 0 and 100

        // 💡 STATE VARIABLES: Track attempts and set a strict limit
        int attempts = 0; //initialize attempts to track attempt after every guess
        final int MAX_ATTEMPTS = 10; //the max amount of attempts

        System.out.println("=== Welcome to the Number Guessing Game ===");
        System.out.println("I have generated a secret number between 1 and 100.");
        System.out.println("You have " + MAX_ATTEMPTS + " chances to guess it. Good luck!\n");

        while (true) { //loop until they type quit
            // Display remaining lives to the user
            int livesLeft = MAX_ATTEMPTS - attempts;
            System.out.print("[" + livesLeft + " lives left] Enter your guess (or type 'quit'): ");
            String usersGuess = scanner.nextLine(); //prompt user for input

            if (usersGuess.equalsIgnoreCase("quit")) { //if the input string is quit then we break out of the while loop
                System.out.println("Thanks for playing! The number was: " + randomNumber);
                break;
            }
            //so if the guess is not quit then we move towards comparing the value from the input to the randomly generated number
            // we don't even have to make sure that it is a number since we are using try block
            //meaning that if they input some other random ass string other than quit then it would just run the exception and say wrong input

            try {
                int guess = Integer.valueOf(usersGuess); //we are converting their string input into an integer, if this is not a string version of a number than
                // our exception will run

                // 💡 Increment attempts only after a successfully parsed number
                attempts++;

                if (guess == randomNumber) {
                    System.out.println("\n🎉 YOU WIN! You guessed the secret number in " + attempts + " attempts!");
                    break;
                } else if (guess < randomNumber) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }

                // 💡 HARD MODE CHECK: Check if the user just ran out of lives
                if (attempts >= MAX_ATTEMPTS) {
                    System.out.println("\n💀 Game Over! You've used up all " + MAX_ATTEMPTS + " attempts.");
                    System.out.println("The secret number was: " + randomNumber);
                    break;
                }

            } catch (Exception e) {
                // If they type letters, it doesn't cost them a life/attempt
                System.out.println("❌ Error: Not a valid number! Try entering an integer from 1-100.");
            }

            System.out.println(); // Just prints a blank line to keep the terminal clean
        }
    }
}