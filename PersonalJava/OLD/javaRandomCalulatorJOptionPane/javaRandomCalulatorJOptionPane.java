import javax.swing.JOptionPane;

public class javaRandomCalulatorJOptionPane 
{
	public static void main(String[] args)
	{
        // Vars
        double secondNumber, firstNumber;
        double finalNumber;
        // Startup Info
        System.out.println("Calculator!\n");

        // Calulations / UIs
        firstNumber = (int)(Math.random() * 101);  // 0 to 100
        secondNumber = (int)(Math.random() * 101);  // 0 to 100

        finalNumber = firstNumber + secondNumber;

        // Answers
        JOptionPane.showMessageDialog(null, "Your answer to " + firstNumber + " + " + secondNumber + " Equals " + finalNumber);  
	}
} 