package classjava.chapterthree.programmingexercises.paintcalculator;
import java.util.Scanner;
public class paintcalculator {
    public static void main(String[] args) {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars
        int length, width, height;
        double lengthDouble, widthDouble, heightDouble, areaCalc;

        // Input
        System.out.println("Please enter the length of the room. >>");
        length = input.nextInt();

        System.out.println("Please enter the width of the room. >>");
        width = input.nextInt();

        System.out.println("Please enter the height of the room. >>");
        height = input.nextInt();

        // Convert int to double, for inches
        lengthDouble = (double) length;
        widthDouble = (double) width;
        heightDouble = (double) height;

        // Call method
        double price = calculatePaintArea(lengthDouble, widthDouble, heightDouble);
        System.out.print("$" + price);
    
    }
    public static double calculatePaintArea(double lengthDouble, double widthDouble, double heightDouble) 
    {
        // Vars
        double area;
        double gallonsOfPaint;
        final double pricePerGallon = 35.0;
        double price;

        // Calculation
        area = 2 * (lengthDouble + widthDouble) * heightDouble;
        gallonsOfPaint = area / 350;
        price = gallonsOfPaint * pricePerGallon;

        // Print
        System.out.println("The area of " + lengthDouble + " length " + "- " + widthDouble + " width - " + heightDouble + " height " + "is " + area);
        System.out.println(gallonsOfPaint + " gallons of paint, are needed to paint " + area + " sq feet.");
        System.out.println("The price of " + gallonsOfPaint + " gallons of paint is ");
        return price;
    }
    
}
