import java.util.*;
public class AR_NumberGuessingGame {
     public static void main(String[] args) {
        // User Input - Need a scanner
        Scanner input = new Scanner(System.in);  // ✔️ User Input - User Input need a scanner 
        Random rand = new Random(); // initializes a random number 

        System.out.println("\n\n"); // gives spaces in code
        System.out.println("Enter name: ");
        String name = input.nextLine();
        System.out.println("Hello " + name + " :D");
     
        // Gerneral Banter
        System.out.println("how you doing?");
        String responce1 = input.nextLine();
        System.out.println("Today you are feeling, " + responce1 + ". Thank you for telling me how you feel.");
        

        // Instructions on what to do
        System.out.println("\nWhat I am about to do is to generate a random number from 1 to 100.\nYou will then guess to see how close you are to the number.");
        
        // Generate a random number from 1 to 100 - keep it hidden from the user 
        int randomNumber = rand.nextInt(100) + 1; // generates random double 
        // System.out.println("This is the generated random number: " + randomNumber); // FOR TESTING 

        // Ask the user for a guess
        System.out.println("\n");
        System.out.println("Enter number: ");  
        int userGuess = input.nextInt(); // takes in user guess

        if (userGuess == randomNumber){
            System.out.println("You guessed correct " + name + ".");
            System.out.println("This is the generated random number: " + randomNumber);
        }else if (userGuess != randomNumber){
            System.out.println("You are not correct " + name + ".");
        }else {
            // Basic error handeling
            System.out.println("Error detected");

        // User guesses until correct, with hints ("higher/lower")
        // Track number of attempts and display results at the end 
        
        // Print the results 
        // The actual random number generated
        // Number of attempts 
    } // END MAIN
} // END CLASS 