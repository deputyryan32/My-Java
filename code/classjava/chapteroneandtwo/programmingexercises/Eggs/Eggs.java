public class Eggs {
    
    public static void main(String[] args)
    {
        // Vars 
        final double DOZEN_EGG_PRICE = 3.25;
        final double INDIV_PRICE_PER_EGG = 0.45;
        final int orderedEggs = 27;
        final int orderedDozen = 2;
        final int orderedLooseEggs = 3;
        double finalPriceDozen, finalPriceLoose, finalPriceAll;

        // Math
        finalPriceDozen = orderedDozen * DOZEN_EGG_PRICE;
        finalPriceLoose = orderedLooseEggs * INDIV_PRICE_PER_EGG;
        finalPriceAll = finalPriceDozen + finalPriceLoose;

        // Print
        System.out.println("Out of " + orderedEggs + " Eggs.");
        System.out.println("The final price for the dozen eggs is: " + finalPriceDozen);
        System.out.println("The final price for the loose eggs is: " + finalPriceLoose);
        System.out.println("The final price overall is: " + finalPriceAll);
    }    
}