import java.util.Scanner;

public class MileConversionsInteractive {
    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars 
        final double miles;
        final double INCHES_PER_MILE = 63360;
        final double FEET_PER_MILE = 5280;
        final double YARDS_PER_MILE = 1760;
        double finalYards, finalFeet, finalInches;

        // Input
        System.out.println("Please enter how many Miles to calculate >>");
        miles = input.nextInt();

        // Math
        finalInches = miles * INCHES_PER_MILE;
        finalFeet = miles * FEET_PER_MILE;
        finalYards = miles * YARDS_PER_MILE;

        // Print
        System.out.println("Out of " + miles + " Miles, there are:");
        System.out.println(finalInches + " Inches");
        System.out.println(finalFeet + " Feet");
        System.out.println(finalYards + " Yards");
    }    
}