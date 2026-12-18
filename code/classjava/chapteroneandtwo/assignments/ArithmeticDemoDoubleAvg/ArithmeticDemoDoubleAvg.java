import java.util.Scanner;

public class ArithmeticDemoDoubleAvg
{
    public static void main (String[] args)
    {
        // Vars
        int firstNumber;
        int secondNumber;
        int sum;
        int difference;
        double average;

        // Scanner
        Scanner input = new Scanner(System.in);

        // Inputs
        System.out.print("Please enter a integer >> ");
        firstNumber = input.nextInt();
        System.out.print("Please enter another integer >> ");
        secondNumber = input.nextInt();

        // Math
        sum = firstNumber + secondNumber;
        difference = firstNumber - secondNumber;
        average = (double) sum / 2;
        // type casign is when you put any data type like double, int in a ()
        // this will make an int act like a double

        // Print
        System.out.println(firstNumber + " + " + secondNumber + " is " + sum);
        System.out.println(firstNumber + " - " + secondNumber + " is " + difference);
        System.out.println("The average of " + firstNumber + " and " + secondNumber + " is " + average);
    }
}