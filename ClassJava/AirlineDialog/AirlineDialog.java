import javax.swing.JOptionPane;

public class AirlineDialog {
	public static void main (String[] args)
	{
		// Vars
		int selection;
	    boolean isYes;

		// Input
	    selection = JOptionPane.showConfirmDialog(null, "Do you want to upgrade to first class?");
	    isYes = (selection == JOptionPane.YES_OPTION);
		
		// Print
    	JOptionPane.showMessageDialog(null, "You responded " + isYes);
	}
}
