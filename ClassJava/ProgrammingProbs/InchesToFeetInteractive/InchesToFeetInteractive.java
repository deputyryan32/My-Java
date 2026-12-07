import java.util.Scanner;
public class InchesToFeetInteractive {
  
    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars 
        double inches;
        final double INCHES_IN_FOOT = 12.0;
        final double feet, remainingInches;

        // Input
        System.out.println("Please enter how many Inches you want to calculate. >>");
        inches = input.nextInt();

        // Math
        remainingInches = inches % INCHES_IN_FOOT;
        feet = inches / INCHES_IN_FOOT;
        double left = inches / feet;

        // Print
        System.out.println("Out of " + inches + " Inches.\n");
        System.out.println("There are " + feet + " Feet.");
        System.out.println("And there are " + remainingInches + " Inches left.");
    }    
}