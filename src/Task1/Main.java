package Task1;

import Task1.Salary;
import Task1.Staff;

public class Main {
    public static void main(String[] args) {
        Staff employee = new Staff();

        System.out.println("Please enter employee information:");
        employee.initialize1();

        employee.print1();


        double regularHours = 160;
        double hourlyRate = 25.0;
        double overtimeHours = 20;

        double regularSalary = employee.salaryToPay_Sonin_73380(regularHours, hourlyRate);
        double overtimePay = employee.salaryForOvertime_Sonin_73380(overtimeHours, hourlyRate);

        System.out.println("\n Salary Information ");
        System.out.println("Regular Salary: " + regularSalary + "$");
        System.out.println("Overtime Pay: " + overtimePay + "$");
        System.out.println("Total Salary: " + (regularSalary + overtimePay + "$"));


        int yearsOfExperience = 6;
        boolean bonus = Salary.shouldReceiveBonus_Sonin_73380(yearsOfExperience);
        System.out.println("Should receive bonus (after " + yearsOfExperience + " years): " + bonus);
    }
}
