package assignment3;

public class ContractEmployee extends Employee {

    double hra;
    double da;
    double grossSalary;
    double netSalary;

    public ContractEmployee(int empId, String empName, double basicSalary) {
        super(empId, empName, basicSalary);
    }

    @Override
    public void calculateSalary() {

        hra = basicSalary * 0.10;
        da = basicSalary * 0.05;

        grossSalary = basicSalary + hra + da;
        netSalary = grossSalary;
    }

    @Override
    public void displaySalarySlip() {

        System.out.println("\n========== Salary Slip ==========");
        System.out.println("Employee Type : Contract");
        System.out.println("Employee ID   : " + empId);
        System.out.println("Employee Name : " + empName);

        System.out.println("----------------------------");

        System.out.println("Basic Salary : " + basicSalary);
        System.out.println("HRA          : " + hra);
        System.out.println("DA           : " + da);
        System.out.println("PF           : 0");

        System.out.println("----------------------------");

        System.out.println("Gross Salary : " + grossSalary);
        System.out.println("Net Salary   : " + netSalary);


    }

}