package classjava.chapterthree.programmingexercises.bookstorecredit;

import java.util.Scanner;

public class bookstorecredit {
    
    public static void main(String[] args) {
        // Scanner 
        Scanner input = new Scanner(System.in);

        // Vars
        double gradePointAvg;
        String name;

        // Input
        System.out.println("Please enter the students name. >>");
        name = input.nextLine();

        System.out.println("Please enter " + name + "'s Grade Point Avg. >>");
        gradePointAvg = input.nextDouble();

        // Call method
        calculateGrade(gradePointAvg, name);
    }
    public static void calculateGrade(double gradePointAvg, String name) {
        // Vars
        double bookCredit;

        // Calculate
        bookCredit = gradePointAvg * 10;

        // Print result
        System.out.println(name + "has a Grade Point Avg of " + gradePointAvg + ". They have a Book Store Credit of: " + bookCredit);
    }
}