package classjava.chapterthree.programmingexercises.bookstorecredit;

import java.util.Scanner;

public class bookstorecredit {
    
    public static void main(String[] args) {
        // Scanner 
        Scanner input = new Scanner(System.in);

        // Vars
        double gradePointAvg, bookCredit;
        String name;

        // Input
        System.out.println("Please enter the students name. >>");
        name = input.nextLine();

        System.out.println("Please enter " + name + "'s Grade Point Avg. >>");
        gradePointAvg = input.nextDouble();
        calculateGrade();
    }
    public static void calculateGrade(double gradePointAvg, double bookCredit) {
        // Vars and Calculate
        double firstPercentage, secondPercentage;
        firstPercentage = numOneFirst / numTwoFirst * 100;
        secondPercentage = numTwoSec / numOneSec * 100;

        // Print result
        System.out.println(numOneFirst + " is " + firstPercentage + "% of " + numTwoFirst);
        System.out.println(numTwoSec + " is " + secondPercentage + "% of " + numOneSec);
    }
}