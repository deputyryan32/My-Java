package classjava.chapterthree.programmingexercises.percentages;

import java.util.Scanner;

public class percentages {
    public static void main(String[] args) {
        // Scanner 
        Scanner input = new Scanner(System.in);

        // Vars
        double numOneFirst, numTwoFirst;
        double numOneSec, numTwoSec;

        // Input
        System.out.println("Please enter 1 number. >>");
        numOneFirst = input.nextDouble();

        System.out.println("Please enter a second number. >>");
        numTwoFirst = input.nextDouble();

        // Assigning
        numOneSec = numOneFirst;
        numTwoSec = numTwoFirst;

        // Call other method to calculate
        computePercentage(numOneFirst, numTwoFirst, numOneSec, numTwoSec);
        computePercentage(numOneFirst, numTwoFirst, numOneSec, numTwoSec);
    }
    public static void computePercentage(double numOneFirst, double numTwoFirst, double numOneSec, double numTwoSec) {
        // Vars and Calculate
        double firstPercentage, secondPercentage;
        firstPercentage = numOneFirst / numTwoFirst * 100;
        secondPercentage = numTwoSec / numOneSec * 100;

        // Print result
        System.out.println(numOneFirst + " is " + firstPercentage + "% of " + numTwoFirst);
        System.out.println(numTwoSec + " is " + secondPercentage + "% of " + numOneSec);
    }
}
