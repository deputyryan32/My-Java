package classjava.chapterthree.programmingexercises.numbersdemo;

import java.util.Scanner;

public class numbersdemo {
    public static void main(String[] args) {
        // Scanner
        Scanner input = new Scanner(System.in);
        
        // Vars
        int numOne, numTwo;

        // Input
        System.out.println("Please enter 1 number. >>");
        numOne = input.nextInt();

        System.out.println("Please enter a second number. >>");
        numTwo = input.nextInt();

        // Calculate
        displayTwiceTheNumber(numOne, numTwo);
        displayNumberPlusFive(numOne, numTwo);
        displayNumberSquared(numOne, numTwo);
    }
    public static void displayTwiceTheNumber(int numOne, int numTwo)
    {   
        // Vars
        int numOneTwice = numOne * 2;
        int numTwoTwice = numTwo * 2;

        // Print and Calculate
        System.out.println("The number twice is: " + numOneTwice);
        System.out.println("The number twice is: " + numTwoTwice);
    }
    public static void displayNumberPlusFive(int numOne, int numTwo)
    {
        // Vars
        int numOnePlusFive = numOne + 5;
        int numTwoPlusFive = numTwo + 5;

        // Print and Calculate
        System.out.println("The number + five is: " + numOnePlusFive);
        System.out.println("The number + five is: " + numTwoPlusFive);
    }
    public static void displayNumberSquared(int numOne, int numTwo)
    {
        // Vars
        int numOneSquared = numOne * numOne;
        int numTwoSquared = numTwo * numTwo;

        // Print and Calculate
        System.out.println("The number squared is: " + numOneSquared);
        System.out.println("The number squared is: " + numTwoSquared);
    }
}
