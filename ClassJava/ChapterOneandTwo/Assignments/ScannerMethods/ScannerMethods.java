import java.util.Scanner;

public class ScannerMethods
{
	public static void main(String[] args)
	{
		// Scanner
		Scanner input = new Scanner(System.in);

		// Vars
		int number;
		double doubleNum;
		String words;

		// Input
		System.out.println("Enter a number >>");
		number = input.nextInt();
		System.out.println("Number is " + number);

		System.out.println("Enter a Double Number >>");
		doubleNum = input.nextDouble();
		System.out.println("Double Number is " + doubleNum);
		
		System.out.println("Enter some words >>");
		input.nextLine();
		words = input.nextLine();
		System.out.println("Your words are " + words);
	}
}