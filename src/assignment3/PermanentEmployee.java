package assignment3;

public class PermanentEmployee extends Employee {

    double hra;
    double da;
    double pf;
    double grossSalary;
    double netSalary;

    public PermanentEmployee(int empId, String empName, double basicSalary) {
        super(empId, empName, basicSalary);
    }

    @Override
    public void calculateSalary() {

        hra = basicSalary * 0.20;
        da = basicSalary * 0.10;
        pf = basicSalary * 0.12;

        grossSalary = basicSalary + hra + da;
        netSalary = grossSalary - pf;
    }

    @Override
    public void displaySalarySlip() {

        System.out.println("\nSalary Slip");
        System.out.println("Employee Type : Permanent");
        System.out.println("Employee ID   : " + empId);
        System.out.println("Employee Name : " + empName);

        System.out.println("----------------------------");

        System.out.println("Basic Salary : " + basicSalary);
        System.out.println("HRA          : " + hra);
        System.out.println("DA           : " + da);
        System.out.println("PF           : " + pf);

        System.out.println("----------------------------");

        System.out.println("Gross Salary : " + grossSalary);
        System.out.println("Net Salary   : " + netSalary);

    }

}