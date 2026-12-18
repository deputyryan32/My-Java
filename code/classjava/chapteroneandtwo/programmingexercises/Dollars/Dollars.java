import java.util.Scanner;

public class Dollars {
    
    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars 
        int totalDollars;
        int twentyDollar, tenDollar, fiveDollar, oneDollar;

        // Input
        System.out.println("Please enter how many Dollars you have. >>");
        totalDollars = input.nextInt();

        // Math
        twentyDollar = totalDollars / 20;
        tenDollar = totalDollars / 10;
        fiveDollar = totalDollars / 5;
        oneDollar = totalDollars / 1;

        // Print
        System.out.println("Total Twentys: " + twentyDollar);
        System.out.println("Total Tens: " + tenDollar);
        System.out.println("Total Fives: " + fiveDollar);
        System.out.println("Total Ones: " + oneDollar);
    }    
}