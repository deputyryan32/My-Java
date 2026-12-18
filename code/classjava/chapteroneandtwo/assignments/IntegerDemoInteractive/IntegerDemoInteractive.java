import java.util.Scanner;

public class IntegerDemoInteractive
{
	public static void main(String[] args)
	{
		// Vars
		int anInt;
		byte aByte;
		short aShort;
		long aLong;

		// Scanner
		Scanner input = new Scanner(System.in);

		// Inputs
		System.out.println("Please enter a integer >>");
		anInt = input.nextInt();
		System.out.println("Please enter a byte integer >>");
		aByte = input.nextByte();
		System.out.println("Please enter a short integer >>");
		aShort = input.nextShort();
		System.out.println("Please enter a long integer >>");
		aLong = input.nextLong();

		// Scanner
		System.out.println("Your integer is " + anInt);
		System.out.println("Your byte integer is " + aByte);
		System.out.println("Your short integer is " + aShort);
		System.out.println("Your long integer is " + aLong);
	}
}