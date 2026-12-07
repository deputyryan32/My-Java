import javax.swing.JOptionPane;

public class javaCalulatorJOptionPane 
{
	public static void main(String[] args)
	{
        String secondNumberString, firstNumberString;
        int secondNumber, firstNumber;
        System.out.println("Addition Calculator! \n");
        firstNumberString = JOptionPane.showInputDialog(null, "Enter First Number", "Addition Calculator", JOptionPane.INFORMATION_MESSAGE);
        secondNumberString = JOptionPane.showInputDialog(null, "Enter Second Number", "Addition Calculator", JOptionPane.INFORMATION_MESSAGE);
        firstNumber = Integer.parseInt(firstNumberString);
        secondNumber = Integer.parseInt(secondNumberString);
        int finalNum = firstNumber + secondNumber;
        JOptionPane.showMessageDialog(null, "Your answer to " + firstNumber + " + " + secondNumber + " Equals " + finalNum);  
	}
} 