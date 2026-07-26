package assignment1;

import java.util.Scanner;

public class BankManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount account = null;

        int choice;

        do {

            System.out.println("\n1.Create");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Balance");
            System.out.println("5.Transaction");
            System.out.println("6.Exit");

            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Account No : ");
                int no = sc.nextInt();

                sc.nextLine();

                System.out.print("Name : ");
                String name = sc.nextLine();

                account = new BankAccount(no, name);

                break;

            case 2:

                System.out.print("Amount : ");
                account.deposit(sc.nextDouble());

                break;

            case 3:

                System.out.print("Amount : ");

                try {

                    account.withdraw(sc.nextDouble());

                } catch (Exception e) {

                    System.out.println(e.getMessage());

                }

                break;

            case 4:

                account.showBalance();

                break;

            case 5:

                account.history();

                break;

            }

        } while (choice != 6);

        sc.close();
    }

}