import java.util.Scanner;

public class ScannerMethods
{
	public static void main(String[] args)
	{
		System.out.println("Enter a number >>");
		Scanner input = new Scanner(System.in);
		int number;
		number = input.nextInt();
		System.out.println("Number is " + number);
		double doubleNum;
		System.out.println("Enter a Double Number >>");
		doubleNum = input.nextDouble();
		System.out.println("Double Number is " + doubleNum);
		String words;
		System.out.println("Enter some words >>");
		input.nextLine();
		words = input.nextLine();
		System.out.println("Your words are " + words);
	}
}