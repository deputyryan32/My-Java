package classjava.chapterthree.programmingexercises.jobpricing;
import java.util.Scanner;

public class jobpricing {
    public static void main(String[] args) {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars
        int costOfMaterials, hoursOfWork, hoursOfTraval;
        final int costPerHourOfWork = 34;
        final int costPerHourOfTravel = 12;
        String nameOfJob;

        System.out.println("What is the name of the job? >>");
        nameOfJob = input.nextLine();

        System.out.println("What is the cost of materials? >>");
        costOfMaterials = input.nextInt();

        System.out.println("How many hours of work are required? >>");
        hoursOfWork = input.nextInt();

        System.out.println("How many hours of travel are required? >>");
        hoursOfTraval = input.nextInt();

        int price = calculatePrice(costOfMaterials, hoursOfWork, hoursOfTraval, costPerHourOfWork, costPerHourOfTravel);
        System.out.println(nameOfJob + " will cost us around $" + price);
    }
    public static int calculatePrice(int costOfMaterials, int hoursOfWork, int hoursOfTraval, int costPerHourOfWork, int costPerHourOfTravel) 
    {
        int price, costOfWorkHours, costOfHoursOfTravel;
        costOfWorkHours = hoursOfWork * costPerHourOfWork;
        costOfHoursOfTravel = hoursOfTraval * costPerHourOfTravel;
        price = costOfMaterials + costOfHoursOfTravel + costOfWorkHours;
        return price;
    }
}
