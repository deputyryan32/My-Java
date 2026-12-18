import java.util.Scanner;

public class ChiliToGoProfit {
    
    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars 
        final double adultsMealPrice = 7.00;
        final double childsMealPrice = 4.00;
        final double adultsMealProductionCost = 4.35;
        final double childsMealProductionCost = 3.10;

        int adultMealCount, childMealCount;
        double finalPriceAdult, finalPriceChild, finalPriceAll;
        double adultMealProfit, childMealProfit, finalAdultProfit, finalChildProfit;

        // Input
        System.out.println("Please enter how many Adult Meals you want. >>");
        adultMealCount = input.nextInt();

        System.out.println("Please enter how many Child Meals you want. >>");
        childMealCount = input.nextInt();

        // Math
        finalPriceAdult = adultsMealPrice * adultMealCount;
        finalPriceChild = childMealCount * childsMealPrice;
        finalPriceAll = finalPriceChild + finalPriceAdult;
        adultMealProfit = adultsMealPrice - adultsMealProductionCost;
        childMealProfit = childsMealPrice - childsMealProductionCost;
        finalAdultProfit = adultMealProfit * adultMealCount;
        finalChildProfit = childMealProfit * childMealCount;

        // Print
        System.out.println("You Ordered " + adultMealCount + " Adult Meals.");
        System.out.println("You Ordered " + childMealCount + " Child Meals.");
        System.out.println("The final price for the Adult Meals: $" + finalPriceAdult);
        System.out.println("The final price for the Child Meals: $" + finalPriceChild);
        System.out.println("The final price overall is: $" + finalPriceAll);
        System.out.println("The Adult Meal profit per meal is: $" + adultMealProfit);
        System.out.println("The Child Meal profit per meal is: $" + childMealProfit);
        System.out.println("The Adult Meal profit is: $" + finalAdultProfit);
        System.out.println("The Child Meal profit is: $" + finalChildProfit);
    }    
}