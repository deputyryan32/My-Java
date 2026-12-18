import java.util.Scanner;

public class MinutesConversion {

    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars 
        int totalMinutes;
        int days, hours;

        // Input
        System.out.println("Please enter how many Minutes you want to convert. >>");
        totalMinutes = input.nextInt();

        // Math
        days = totalMinutes / 1440;
        hours = totalMinutes / 60;

        // Print
        System.out.println("Total Days: " + days);
        System.out.println("Total Hours: " + hours);
    }    
}