import java.util.Scanner;

public class ChiliToGo {
    
    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars 
        final double adultsMealPrice = 7.00;
        final double childsMealPrice = 4.00;
        int adultMealCount, childMealCount;
        double finalPriceAdult, finalPriceChild, finalPriceAll;

        // Input
        System.out.println("Please enter how many Adult Meals you want. >>");
        adultMealCount = input.nextInt();

        System.out.println("Please enter how many Child Meals you want. >>");
        childMealCount = input.nextInt();

        // Math
        finalPriceAdult = adultsMealPrice * adultMealCount;
        finalPriceChild = childMealCount * childsMealPrice;
        finalPriceAll = finalPriceChild + finalPriceAdult;

        // Print
        System.out.println("You Ordered " + adultMealCount + " Adult Meals.");
        System.out.println("You Ordered " + childMealCount + " Child Meals.");
        System.out.println("The final price for the Adult Meals: " + finalPriceAdult);
        System.out.println("The final price for the Child Meals: " + finalPriceChild);
        System.out.println("The final price overall is: " + finalPriceAll);
    }    
}