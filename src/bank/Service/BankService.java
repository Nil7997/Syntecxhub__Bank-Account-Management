package bank.Service;

import java.util.HashMap;
import java.util.Map;

import bank.Model.Account;

public class BankService {

    private Map<Integer, Account> accounts = new HashMap<>();

    public void createAccount(Account acc) {
        if (accounts.containsKey(acc.getAcno())) {
            System.out.println("Account already exists.");
            return;
        }
        accounts.put(acc.getAcno(), acc);
        System.out.println("Account created successfully.");
    }

    public void deposit(int acno, double amount) {
        Account acc = accounts.get(acno);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }
        acc.setBalance(acc.getBalance() + amount);
        System.out.println("Amount deposited successfully.");
    }

    public void withdraw(int acno, double amount) {
        Account acc = accounts.get(acno);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }
        if (amount <= 0 || amount > acc.getBalance()) {
            System.out.println("Invalid or insufficient balance.");
            return;
        }
        acc.setBalance(acc.getBalance() - amount);
        System.out.println("Amount withdrawn successfully.");
    }

    public void checkBalance(int acno) {
        Account acc = accounts.get(acno);
        if (acc == null) {
            System.out.println("Account not found.");
        } else {
            System.out.println("Current Balance: ₹" + acc.getBalance());
        }
    }

    public void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }
        for (Account acc : accounts.values()) {
            System.out.println(acc);
        }
    }
}
