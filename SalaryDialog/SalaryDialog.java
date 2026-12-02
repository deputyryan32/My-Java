import javax.swing.JOptionPane;

public class SalaryDialog
{
	public static void main(String[] args)
	{
		String wageString, dependantsString;
		double wage, weeklyPay;
		int dependants;
		final double HOURS_IN_WEEK = 37.5;
		wageString = JOptionPane.showInputDialog(null, "Enter employee's hourly wage", "Salary Dialog 1", JOptionPane.INFORMATION_MESSAGE);
		weeklyPay = Double.parseDouble(wageString) * HOURS_IN_WEEK;
		dependantsString = JOptionPane.showInputDialog(null, "How many dependants?", "Salary Dialog 2", JOptionPane.QUESTION_MESSAGE);
		dependants = Integer.parseInt(dependantsString);
		JOptionPane.showMessageDialog(null, "Weekly salary is $" + weeklyPay + "\nDeductions will be made for " + dependants + " dependants");
	}
}