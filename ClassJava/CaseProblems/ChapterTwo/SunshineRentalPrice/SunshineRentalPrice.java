import java.util.Scanner;

public class SunshineRentalPrice {
    public static void main(String[] args)
	{
		// Scanner
		Scanner input = new Scanner(System.in);

		// Vars
        final double RENTAL_PRICE_PER_HOUR = 40.00;
		final double RENTAL_PRICE_PER_ADDITIONAL_MIN = 1.0;
		int hours, minutes;

		// Advertisement
		System.out.println("sssssssssssssssssssssssssssssssssssssssssss");
		System.out.println("Sunshine Seashore makes it fun in the sun.");
        System.out.println("sssssssssssssssssssssssssssssssssssssssssss"); 

		// Input
		System.out.println("Enter number of hours you would like to rent for. >>");
		hours = input.nextInt();

		System.out.println("Enter number of additional minutes you stayed for. >>");
		minutes = input.nextInt();

		// Math
		double hoursPrice = hours * RENTAL_PRICE_PER_HOUR;
		double minutesPrice = minutes * RENTAL_PRICE_PER_ADDITIONAL_MIN;
		double overallPrice = hoursPrice + minutesPrice;

		// Printing
		System.out.println("The price per hour of rent is $" + RENTAL_PRICE_PER_HOUR);
		System.out.println("The price per additional minutes stayed is $" + RENTAL_PRICE_PER_ADDITIONAL_MIN);
		System.out.println("You stayed for " + hours + " hours and have to pay $" + hoursPrice);
		System.out.println("But you also stayed for " + minutes + " additional minutes and have to pay $" + minutesPrice);
		System.out.println("So your overall price for your trip is $" + overallPrice);
	}
}
