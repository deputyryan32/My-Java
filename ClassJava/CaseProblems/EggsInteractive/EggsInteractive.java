import java.util.Scanner;
public class EggsInteractive {
    
    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars 
        final double DOZEN_EGG_PRICE = 3.25;
        final double INDIV_PRICE_PER_EGG = 0.45;
        int orderedEggs;
        final int orderedDozen;
        final int orderedLooseEggs;
        final int EGGS_IN_DOZEN = 12;
        double finalPriceDozen, finalPriceLoose, finalPriceAll;

        // Input
        System.out.println("Please enter how many Eggs you want to calculate. >>");
        orderedEggs = input.nextInt();

        orderedDozen = orderedEggs / EGGS_IN_DOZEN;
        orderedLooseEggs = orderedEggs % EGGS_IN_DOZEN;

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