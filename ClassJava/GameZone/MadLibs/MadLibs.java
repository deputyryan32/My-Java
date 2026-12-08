import java.util.Scanner;

public class MadLibs {

    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        // Vars
        String firstNoun, secNoun, firstAdjective, pastTenseVerb;

        // Input
        System.out.println("Please enter 1 Noun >>");
        firstNoun = input.nextLine();

        System.out.println("Please enter another Noun >>");
        secNoun = input.nextLine();

        System.out.println("Please enter 1 Adjective >>");
        firstAdjective = input.nextLine();

        System.out.println("Please enter 1 Past Tense Verb >>");
        pastTenseVerb = input.nextLine();

        System.out.println("Printing >>");
        System.out.println("Chosen Words: " + firstNoun + " " + secNoun + " " + firstAdjective + " " + pastTenseVerb);
        System.out.println(firstNoun + " " + secNoun + " " + firstAdjective + " " + pastTenseVerb);
    }    
}