import javax.swing.JOptionPane;

public class javaInputInfoJOptionPane {
	public static void main(String[] args)
	{
        // Vars
        String firstName, middleName, lastName;
        String birthYearString, currentYearString;
        int birthYear, currentYear, age;

        // Inputs
        firstName = JOptionPane.showInputDialog(null, "Enter Your First Name", "Info", JOptionPane.INFORMATION_MESSAGE);
        middleName = JOptionPane.showInputDialog(null, "Enter Your Middle Name", "Info", JOptionPane.INFORMATION_MESSAGE);
        lastName = JOptionPane.showInputDialog(null, "Enter Your Last Name", "Info", JOptionPane.INFORMATION_MESSAGE);
        birthYearString = JOptionPane.showInputDialog(null, "Enter Your Birth Year", "Info", JOptionPane.INFORMATION_MESSAGE);
        currentYearString = JOptionPane.showInputDialog(null, "Enter The Current Year", "Info", JOptionPane.INFORMATION_MESSAGE);
        
        // Math
        birthYear = Integer.parseInt(birthYearString);
        currentYear = Integer.parseInt(currentYearString);
        age = currentYear - birthYear;
        
        // Print
        JOptionPane.showMessageDialog(null, "Your name is " + firstName + " " + middleName + " " + lastName + "\n" + "Your Age Is " + age);  
	}
}
