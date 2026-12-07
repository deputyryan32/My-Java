import java.util.Scanner;

public class MileConversionsInteractive {
    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars
        final int miles;
        int inchesInMile = 63360;
        int feetInMile = 5280;
        int yardsInMile = 1760;
        int finalYards, finalFeet, finalInches;

        // Input
        System.out.println("Please enter how many Miles to calculate >>");
        miles = input.nextInt();

        // Math
        finalInches = miles * inchesInMile;
        finalFeet = miles * feetInMile;
        finalYards = miles * yardsInMile;

        // Print
        System.out.println("Out of " + miles + " Miles, there are:");
        System.out.println(finalInches + " Inches");
        System.out.println(finalFeet + " Feet");
        System.out.println(finalYards + " Yards");
    }    
}