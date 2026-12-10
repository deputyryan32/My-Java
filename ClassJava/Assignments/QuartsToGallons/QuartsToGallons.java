public class QuartsToGallons 
{
    public static void main(String[] args)
    {
        // Vers
        final int QUARTS_IN_GALLON = 4;
        int quartsNeeded = 18;
        int gallonsNeeded;
        int extraQuartsNeeded;

        // Math
        extraQuartsNeeded = quartsNeeded % QUARTS_IN_GALLON;
        gallonsNeeded = quartsNeeded / QUARTS_IN_GALLON;

        // Print
        System.out.println("A job that needs " + quartsNeeded + " quarts requires " + gallonsNeeded + " gallons plus " + extraQuartsNeeded + " quarts.");
    }    
}
