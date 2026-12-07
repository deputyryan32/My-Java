import java.util.Scanner;

public class ArithmeticDemoInt 
{
    public static void main (String[] args)
    {
        // Vars
        int firstNumber;
        int secondNumber;
        int sum;
        int difference;
        int average;

        // Scanner
        Scanner input = new Scanner(System.in);

        // Inputs
        System.out.print("Please enter an integer >> ");
        firstNumber = input.nextInt();
        System.out.print("Please enter another integer >> ");
        secondNumber = input.nextInt();

        // Math
        sum = firstNumber + secondNumber;
        difference = firstNumber - secondNumber;
        average = sum / 2;

        // Print
        System.out.println(firstNumber + " + " + secondNumber + " is " + sum);
        System.out.println(firstNumber + " - " + secondNumber + " is " + difference);
        System.out.println("The average of " + firstNumber + " and " + secondNumber + " is " + average);
    }
}