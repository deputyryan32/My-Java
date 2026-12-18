import javax.swing.JOptionPane;

public class numbersdialog
{
	public static void main(String[] args)
	{
		// Vars
		int creditDays = 30;

		// Print
		JOptionPane.showMessageDialog(null, "" + creditDays);
		JOptionPane.showMessageDialog(null, "Every Bill is due in " + creditDays + " days");
	}
}