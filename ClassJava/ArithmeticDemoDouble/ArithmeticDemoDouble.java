import java.util.Scanner;

public class ArithmeticDemoDouble
{
    public static void main (String[] args)
    {
        // Vars
        double firstNumber;
        double secondNumber;
        double sum;
        double difference;
        double average;

        // Scanner
        Scanner input = new Scanner(System.in);

        // Inputs
        System.out.print("Please enter a Double >> ");
        firstNumber = input.nextDouble();
        System.out.print("Please enter another Double >> ");
        secondNumber = input.nextDouble();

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