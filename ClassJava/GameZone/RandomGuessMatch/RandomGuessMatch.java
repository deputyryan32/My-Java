import java.util.Scanner;

public class RandomGuessMatch {
    
    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars 
        int number, guessedNumber;

        // Input
        System.out.println("Please guess a number. >>");
        guessedNumber = input.nextInt();

        // Math
        number = 1 + (int) (Math.random() * 30);

        if (number == guessedNumber) {
            System.out.println("You guessed correctly! The number was: " + number);
        } else {
            System.out.println("You guessed wrong! The number was: " + number);
        }
    }    
}