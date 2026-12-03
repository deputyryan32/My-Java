import java.util.Scanner;

public class javaCalulatorTerm
{
	public static void main(String[] args)
	{
        Scanner input = new Scanner(System.in);
        int firstNum;
        int secNum;
        System.out.println("Addition Calculator! \n");
        System.out.println("Enter first number >>");
        firstNum = input.nextInt();
        System.out.println("Enter sec number >>");
        secNum = input.nextInt();

        int finalNum = firstNum + secNum;
        System.out.println("Your answer is " + finalNum);
	}
}