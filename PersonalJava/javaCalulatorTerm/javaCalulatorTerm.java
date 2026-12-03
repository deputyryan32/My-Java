import java.util.Scanner;

public class javaCalulatorTerm
{
	public static void main(String[] args)
	{
        Scanner input = new Scanner(System.in);
        int firstNumber;
        int secondNumber;
        System.out.println("Addition Calculator! \n");
        System.out.println("Enter First number >>");
        firstNumber = input.nextInt();
        System.out.println("Enter Second number >>");
        secondNumber = input.nextInt();

        int finalNum = firstNumber + secondNumber;
        System.out.println("Your answer is " + finalNum);
	}
}