import java.util.Scanner;

public class MadLibs {

    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars
        String name, object, objectHas, adjective, verb;

        // Input
        System.out.println("Please enter a Name. >>");
        name = input.nextLine();

        System.out.println("Please enter a Object. >>");
        object = input.nextLine();

        System.out.println("Please enter somthing the object in question has. >>");
        objectHas = input.nextLine();

        System.out.println("Please enter a adjective. >>");
        adjective = input.nextLine();

        System.out.println("Please enter a verb. >>");
        verb = input.nextLine();

        System.out.println("Printing >>");
        System.out.println(name + " has a little " + object + ".");
        System.out.println("Its " + objectHas + " was " + adjective + " as snow");
        System.out.println("And everywhere that " + name + " " + verb + ",\n" + "the " + object + " was sure to go.");
    }    
}