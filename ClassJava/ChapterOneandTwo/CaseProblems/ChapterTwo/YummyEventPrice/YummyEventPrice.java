import java.util.Scanner;

public class YummyEventPrice {
    public static void main(String[] args)
	{
		// Scanner
		Scanner input = new Scanner(System.in);

		// Vars
        final double GUEST_PRICE = 35.00;
        final int LARGE_EVENT = 50;
		double price;
		int guests;

		// Input
		System.out.println("Enter number of guests. >>");
		guests = input.nextInt();
		System.out.println("******************************************");
		System.out.println("Yummy makes the food that makes it a party.");
		System.out.println("******************************************");

		// Math
		price = guests * GUEST_PRICE;

		// Printing
		System.out.println("The price of an event with " + guests + " guests at $" + GUEST_PRICE + " per guest is $" + price);
		System.out.println("Wether if this is a large event is " + (guests >= LARGE_EVENT));
	}
}
