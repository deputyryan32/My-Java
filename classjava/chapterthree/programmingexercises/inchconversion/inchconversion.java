package classjava.chapterthree.programmingexercises.inchconversion;
import java.util.Scanner;
public class inchconversion {
    public static void main(String[] args) {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars
        int inches;
        double doubledInches;

        // Input
        System.out.println("Please enter a ammount of inches. >>");
        inches = input.nextInt();

        // Convert int to double, for inches
        doubledInches = (double) inches;
        inchestoFeet(doubledInches);
        inchestoYards(doubledInches);
    }
    // Inches -> Feet
    public static void inchestoFeet(double doubledInches)
    {
        // Vars
        double feet;

        // Calculate feet
        feet = doubledInches / 12;

        // Print
        System.out.println(doubledInches + " inches, is equal to " + feet + " feet");
    }
    // Inches -> Feet
    public static void inchestoYards(double doubledInches)
    {
        // Vars
        double yards, feet;

        // Calculate feet
        feet = doubledInches / 12;

        // Calculate yards from feet
        yards = feet / 3;

        // Print
        System.out.println("There are " + doubledInches + " inches" + " in " + yards + " yards");
    }
}
