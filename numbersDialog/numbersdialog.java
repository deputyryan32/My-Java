import javax.swing.JOptionPane;

public class numbersdialog
{
	public static void main(String[] args)
	{
		int creditDays = 30;
		JOptionPane.showMessageDialog(null, "" + creditDays);
		JOptionPane.showMessageDialog(null, "Every Bill is due in " + creditDays + " days");
	}
}