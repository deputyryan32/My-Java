import javax.swing.JOptionPane;

public class javaCalulatorJOptionPane 
{
	public static void main(String[] args)
	{
        String secNumString, firstNumString;
        int secNum, firstNum;
        System.out.println("Addition Calculator! \n");
        firstNumString = JOptionPane.showInputDialog(null, "Enter First Number", "Addition Calculator", JOptionPane.INFORMATION_MESSAGE);
        secNumString = JOptionPane.showInputDialog(null, "Enter Sec Number", "Addition Calculator", JOptionPane.INFORMATION_MESSAGE);
        firstNum = Integer.parseInt(firstNumString);
        secNum = Integer.parseInt(secNumString);
        int finalNum = firstNum + secNum;
        JOptionPane.showMessageDialog(null, "Your answer to " + firstNum + " + " + secNum + " Equals " + finalNum);  
	}
}