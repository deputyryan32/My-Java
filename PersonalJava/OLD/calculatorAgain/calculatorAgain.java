import javax.swing.JOptionPane;

public class calculatorAgain {
    public static void main(String[] args) {
        // Vars
        int firstNumber, secondNumber, finishedNumber;
        String firstNumberString, secondNumberString;

        // Starting Calculator
        JOptionPane.showMessageDialog(null, "This is a Addition Only Calculator.");  

        // Inputs
        firstNumberString = JOptionPane.showInputDialog(null, "Enter First Number", "Calculator", JOptionPane.PLAIN_MESSAGE);
        secondNumberString = JOptionPane.showInputDialog(null, "Enter Second Number", "Calculator", JOptionPane.PLAIN_MESSAGE);

        // Calculations
        firstNumber = Integer.parseInt(firstNumberString);
        secondNumber = Integer.parseInt(secondNumberString);
        finishedNumber = firstNumber + secondNumber;

        // Print Finish
        JOptionPane.showMessageDialog(null, "Your answer to " + firstNumber + " + " + secondNumber + " Equals " + finishedNumber);  
    }
}
