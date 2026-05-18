//This is importing the scanner, used to write text and interact with user
import java.util.Scanner;
//This generates the random number
import java.util.Random;

//basic java setup
public class Main {
    public static void main(String[] args) {
        // Setup scanner object
        Scanner scanner = new Scanner(System.in);
        //setup random number generator
        Random random = new Random();
        
        //it goes from 0 to 1 less than the number. So, the function generates 0 to 99 as a number. The plus one makes this range 1 higher, 1 to 100 
        int secretNum = random.nextInt(100) + 1; 
        //number of attempts user makes
        int attempts = 0;
        //false until the player guesses
        boolean hasWon = false;

        //writing text
        System.out.println("Welcome to the Number Trial!");
        System.out.println("I'm thinking of a number between 1 and 100.");

        // Main game loop
        //while not won, while not guessed
        while (!hasWon) {
            System.out.print("Enter your guess: ");
            //guess is whatever they type in
            int guess = scanner.nextInt();
            //they guessed, so attempts went up
            attempts++;
            
            //pretty self explanatory tbh
            if (guess < secretNum) {
                System.out.println("Higher! Try again.");
            } else if (guess > secretNum) {
                System.out.println("Lower! Try again.");
            } else {
                //this makes they guessed the number
                //they won, so the loop wont repeat again
                hasWon = true;
                //print ending line
                System.out.println("Correct! You found it in " + attempts + " tries.");
            }
        }
    }
}
