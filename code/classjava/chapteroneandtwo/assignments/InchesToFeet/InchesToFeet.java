public class InchesToFeet {
    
    public static void main(String[] args)
    {
        // Vars 
        final double inches = 80.0;
        final double INCHES_IN_FOOT = 12.0;
        final double feet, remainingInches;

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