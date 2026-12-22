
import Exceptions.InsufficientFundsException;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n1. Create account  2. Deposit  3. Withdraw");
            System.out.println("4. Transfer  5. View account  0. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1 -> { System.out.println("Enter account number");
                                String accountNumber = scanner.nextLine();
                                System.out.println("Owner Name: ");
                                String ownerName = scanner.nextLine();
                                System.out.println("initial balance: ");
                                double balance = scanner.nextDouble();
                                scanner.nextLine();
                                bank.addAccount(new Account(accountNumber, ownerName, balance));
                                System.out.println("Account created successfully");
                                }
                    case 2 -> {
                                System.out.println("Enter account Number");
                                String accountNumber = scanner.nextLine();
                                System.out.println("Amount: ");
                                double Amount = scanner.nextDouble();
                                scanner.nextLine();
                                bank.findAccount(accountNumber).deposit(Amount);
                    }
                    case 3 -> {
                                System.out.println("Enter account Number");
                                String accountNumber = scanner.nextLine();
                                System.out.println("Amount: ");
                                double Amount = scanner.nextDouble();
                                scanner.nextLine();
                                bank.findAccount(accountNumber).withdraw(Amount);
                                System.out.println("Account withdrawal successful");}
                    case 4 -> {
                                System.out.println("From account number: ");
                                String fromNumber = scanner.nextLine();
                                System.out.print("To account number: ");
                                String toNumber = scanner.nextLine();
                                System.out.println("Amount: ");
                                double Amount = scanner.nextDouble();
                                    scanner.nextLine();
                                 bank.transfer(fromNumber, toNumber, Amount);
                                System.out.println("Transfer successful");
                    }
                    case 5 -> {
                                System.out.println("Enter account number");
                                String accountNumber = scanner.nextLine();
                                System.out.println(bank.findAccount(accountNumber));
                    }
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option.");
                }
            } catch (InsufficientFundsException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }
}