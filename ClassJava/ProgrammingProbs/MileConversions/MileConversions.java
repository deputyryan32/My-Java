public class MileConversions {
    
    public static void main(String[] args)
    {
        // Vars
        final int miles;
        int inchesInMile = 63360;
        int feetInMile = 5280;
        int yardsInMile = 1760;
        int finalYards, finalFeet, finalInches;
        miles = 3;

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