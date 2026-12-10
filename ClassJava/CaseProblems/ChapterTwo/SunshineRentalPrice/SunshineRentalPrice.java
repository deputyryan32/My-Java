import java.util.Scanner;

public class SunshineRentalPrice {
    public static void main(String[] args)
	{
		// Scanner
		Scanner input = new Scanner(System.in);

		// Vars
        final double RENTAL_PRICE_PER_HOUR = 40.00;
		final double RENTAL_PRICE_PER_ADDITIONAL_MIN = 1.0;
		int minutes, hours, additionalMinutes;
		double cost;

		// Advertisement
		System.out.println("sssssssssssssssssssssssssssssssssssssssssss");
		System.out.println("Sunshine Seashore makes it fun in the sun.");
        System.out.println("sssssssssssssssssssssssssssssssssssssssssss"); 

		// Input
		System.out.println("How many minutes did you rent the equipment for? >>");
		minutes = input.nextInt();

		// Math
		hours = minutes / 60;
		additionalMinutes = minutes % 60;
		cost = hours * RENTAL_PRICE_PER_HOUR + additionalMinutes * RENTAL_PRICE_PER_ADDITIONAL_MIN;

		// Printing
		System.out.println("The price per hour of rent is $" + RENTAL_PRICE_PER_HOUR);
		System.out.println("The price per additional minutes stayed is $" + RENTAL_PRICE_PER_ADDITIONAL_MIN);
		System.out.println("You rented the equipmet for " + hours + " hours and " + additionalMinutes + " minutes.");
		System.out.println("You rental cost is " + cost);
	}
}
