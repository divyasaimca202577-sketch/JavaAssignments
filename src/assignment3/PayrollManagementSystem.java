package assignment3;

import java.util.Scanner;

public class PayrollManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Employee Payroll System");

        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Employee Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Basic Salary : ");
        double salary = sc.nextDouble();

        System.out.println("\nSelect Employee Type");
        System.out.println("1. Permanent");
        System.out.println("2. Contract");

        System.out.print("Enter Choice : ");
        int choice = sc.nextInt();

        Employee emp;

        if (choice == 1) {

            emp = new PermanentEmployee(id, name, salary);

        } else {

            emp = new ContractEmployee(id, name, salary);

        }

        emp.calculateSalary();

        emp.displaySalarySlip();

        sc.close();

    }

}