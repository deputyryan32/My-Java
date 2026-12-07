import java.util.Scanner;

public class QuartsToGallonsInteractive 
{
    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars
        final int QUARTS_IN_GALLON = 4;
        int quartsNeeded, gallonsNeeded;

        // Input
        System.out.println("Please enter how many Quarts you need >>");
        quartsNeeded = input.nextInt();
        
        // Math
        int extraQuartsNeeded = quartsNeeded % QUARTS_IN_GALLON;
        gallonsNeeded = quartsNeeded / QUARTS_IN_GALLON;

        // Print
        System.out.println("A job that needs " + quartsNeeded + " quarts requires " + gallonsNeeded + " gallons plus " + extraQuartsNeeded + " quarts.");
    }    
}