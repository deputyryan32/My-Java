import javax.swing.JOptionPane;

public class SalaryDialog
{
	public static void main(String[] args)
	{
		// Vars
		String wageString, dependantsString;
		double wage, weeklyPay;
		int dependants;
		final double HOURS_IN_WEEK = 37.5;

		// Inputs
		wageString = JOptionPane.showInputDialog(null, "Enter employee's hourly wage", "Salary Dialog 1", JOptionPane.INFORMATION_MESSAGE);
		dependantsString = JOptionPane.showInputDialog(null, "How many dependants?", "Salary Dialog 2", JOptionPane.QUESTION_MESSAGE);

		// Math
		weeklyPay = Double.parseDouble(wageString) * HOURS_IN_WEEK;
		dependants = Integer.parseInt(dependantsString);

		// Print
		JOptionPane.showMessageDialog(null, "Weekly salary is $" + weeklyPay + "\nDeductions will be made for " + dependants + " dependants");
	}
}