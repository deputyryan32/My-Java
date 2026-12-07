import java.util.Scanner;

public class javaInputInfo {
	public static void main(String[] args)
	{
        Scanner input = new Scanner(System.in);
        String firstName, middleName, lastName;
        int birthYear, currentYear, age;

        System.out.println("Hello! Please enter your First Name! >>");
        firstName = input.nextLine();

        System.out.println("Please enter your Middle Name! >>");
        middleName = input.nextLine();

        System.out.println("Please enter your Last Name! >>");
        lastName = input.nextLine();

        System.out.println("Please enter your Birth Year! >>");
        birthYear = input.nextInt();

        System.out.println("Please enter your Current Year! >>");
        currentYear = input.nextInt();

        age = currentYear - birthYear;

        System.out.println("Your name is " + firstName + " " + middleName + " " + lastName);
        System.out.println("Your age is " + age);
	}
}
