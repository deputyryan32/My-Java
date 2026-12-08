import java.util.Scanner;

public class ElectionStatistics {
    
    public static void main(String[] args)
    {
        // Scanner
        Scanner input = new Scanner(System.in);

        String partyOne, partyTwo, partyThree;
        int partyOneVotes, partyTwoVotes, partyThreeVotes, totalVotes;
        
        // Input
        System.out.println("Enter a party name. >>");
        partyOne = input.nextLine();

        System.out.println("Enter a 2nd party name. >>");
        partyTwo = input.nextLine();

        System.out.println("Enter a 3rd party name. >>");
        partyThree = input.nextLine();

        System.out.println("Please enter how many votes " + partyOne + " revived. >>>");
        partyOneVotes = input.nextInt();

        System.out.println("Please enter how many votes " + partyTwo + " revived. >>>");
        partyTwoVotes = input.nextInt();

        System.out.println("Please enter how many votes " + partyThree + " revived. >>>");
        partyThreeVotes = input.nextInt();

        // Math
        totalVotes = partyOneVotes + partyTwoVotes + partyThreeVotes;
        double partyOneVotesPer = (double) partyOneVotes / totalVotes * 100;
        double partyTwoVotesPer = (double) partyTwoVotes / totalVotes * 100;
        double partyThreeVotesPer = (double) partyThreeVotes / totalVotes * 100;

        // Print
        System.out.println("Total Votes: " + totalVotes);

        System.out.println("Total Votes for " + partyOne + " are: " + partyOneVotes);
        System.out.println("Total Votes for " + partyTwo + " are: " + partyTwoVotes);
        System.out.println("Total Votes for " + partyThree + " are: " + partyThreeVotes);

        System.out.println("Total Votes Percentage for " + partyOne + " are: " + partyOneVotesPer);
        System.out.println("Total Votes Percentage for " + partyTwo + " are: " + partyTwoVotesPer);
        System.out.println("Total Votes Percentage for " + partyThree + " are: " + partyThreeVotesPer);
    }    
}