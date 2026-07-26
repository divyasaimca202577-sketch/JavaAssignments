package assignment1;

import java.util.ArrayList;

public class BankAccount {

    int accountNo;
    String name;
    double balance;

    ArrayList<String> history = new ArrayList<>();

    public BankAccount(int accountNo, String name) {

        this.accountNo = accountNo;
        this.name = name;
        balance = 0;
    }

    public void deposit(double amount) {

        balance += amount;

        history.add("Deposited : " + amount);
    }

    public void withdraw(double amount) throws InsufficientBalanceException {

        if (amount > balance)
            throw new InsufficientBalanceException("Insufficient Balance");

        balance -= amount;

        history.add("Withdraw : " + amount);
    }

    public void showBalance() {

        System.out.println("Balance : " + balance);
    }

    public void history() {

        for (String s : history)
            System.out.println(s);
    }

}