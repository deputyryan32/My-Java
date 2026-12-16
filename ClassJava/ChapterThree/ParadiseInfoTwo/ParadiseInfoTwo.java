package classjava.chapterthree.paradiseinfotwo;
import java.util.Scanner;

public class paradiseinfotwo {
    public static void main(String[] args) {
        double price, discount, savings;
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Smart Electronics");
        System.out.println("");
        System.out.println("Enter cutoff price for discount. >>");
        price = keyboard.nextDouble();
        System.out.println("Enter discount rate as a whole number. >>");
        discount = keyboard.nextDouble();
        savings = computeDiscountInfo(price, discount);
        System.out.println("Special this week on any service over " + price);
        System.out.println("Discount of " + discount + " percent");
        System.out.println("That's a savings of at least $" + savings);
    }
    public static double computeDiscountInfo(double price, double discountRate)
    {
       double savings;
       savings = price * discountRate / 100;
       return savings;
    }
}
