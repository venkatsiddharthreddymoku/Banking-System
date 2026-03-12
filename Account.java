
import java.util.*;

class Account {
    int accountNumber;
    String name;
    double balance;

    List<String> transactionHistory = new ArrayList<>();

    public Account(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if(balance >= amount) {
            balance -= amount;
            transactionHistory.add("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public void showTransactions() {
        if(transactionHistory.isEmpty()){
            System.out.println("No transactions yet.");
            return;
        }
        for(String t : transactionHistory) {
            System.out.println(t);
        }
    }
}
