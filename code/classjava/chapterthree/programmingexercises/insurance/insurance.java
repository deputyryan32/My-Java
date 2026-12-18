package classjava.chapterthree.programmingexercises.insurance;
import java.util.Scanner;
public class insurance {
    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars
        int birthYear, currentYear;
        final int ageAdd = 15;
        final int multiBy = 20;
        
        // Input
        System.out.println("What is your birth year? >>");
        birthYear = input.nextInt();

        System.out.println("What is the current year? >>");
        currentYear = input.nextInt();

        int price = calculatePrice(birthYear, currentYear,  ageAdd, multiBy);
        System.out.println(" $" + price);
    }
    public static int calculatePrice(int birthYear, int currentYear, int ageAdd, int multiBy)
    {
        int price;
        int age;

        age = currentYear - birthYear;
        price = age + ageAdd * multiBy;
        System.out.println("You at the age of " + age + " will have to pay ");
        return price;
    }
}
