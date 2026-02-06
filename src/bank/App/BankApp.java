package bank.App;

import java.util.InputMismatchException;
import java.util.Scanner;

import bank.Model.Account;
import bank.Service.BankService;

public class BankApp  {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();
        int choice = 0;

        do {
            try {
                System.out.println("\n===== Bank Account Management =====");
                System.out.println("1. Create Account");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Check Balance");
                System.out.println("5. View All Accounts");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        Account acc = new Account();

                        System.out.print("Account No: ");
                        acc.setAcno(sc.nextInt());
                        sc.nextLine();

                        System.out.print("Name: ");
                        acc.setName(sc.nextLine());

                        System.out.print("Address: ");
                        acc.setAddress(sc.nextLine());

                        System.out.print("Aadhar No: ");
                        acc.setAadharNo(sc.nextLong());

                        System.out.print("PAN No: ");
                        acc.setPanNo(sc.next());

                        System.out.print("Mobile No: ");
                        acc.setMobileNo(sc.nextLong());

                        System.out.print("Gender: ");
                        acc.setGender(sc.next());

                        System.out.print("Initial Balance: ");
                        acc.setBalance(sc.nextDouble());

                        service.createAccount(acc);
                        break;

                    case 2:
                        System.out.print("Account No: ");
                        service.deposit(sc.nextInt(), sc.nextDouble());
                        break;

                    case 3:
                        System.out.print("Account No: ");
                        service.withdraw(sc.nextInt(), sc.nextDouble());
                        break;

                    case 4:
                        System.out.print("Account No: ");
                        service.checkBalance(sc.nextInt());
                        break;

                    case 5:
                        service.viewAllAccounts();
                        break;

                    case 6:
                        System.out.println("Thank you. Application closed.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (InputMismatchException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 6);

        sc.close();
    }
}
