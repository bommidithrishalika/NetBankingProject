package com.vr.netbanking_pwdvalidation;

import java.util.Scanner;

public class NetBankingTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Bank-provided credentials (sample)
        String cid = "987654";
        char[] password = new char[] {'J','y','o','t','h','i','@','3','2','1'};
        int pin = 1122;

        NetBanking hdfc = new NetBanking("JYOTHI", cid, password);

        System.out.println("\t\t\t\t\t Welcome to HDFC NetBanking\n\n\n");
        System.out.println("Login to Netbanking\n");

        System.out.print("Customer ID/User ID: ");
        String id = sc.nextLine();
        if (id.length() < 4 || id.length() > 10 || !id.matches("\\d+")) {
            System.err.println("Customer ID length should be between 4 and 10 digits and numeric.");
            sc.close();
            return;
        }

        System.out.print("Enter your password: ");
        String passwordInput = sc.nextLine();
        char[] enteredPassword = passwordInput.toCharArray();

        // Validate login
        if (hdfc.validateCustomer(id, enteredPassword)) {
            System.out.println("\n\nLogin successful");
            System.out.println("\nWelcome to HDFC BANK " + hdfc.getAccountHolderName() + ".");

            System.out.print("Enter your PIN: ");
            int enteredPin = sc.nextInt();
            if (enteredPin == pin) {
                System.out.println("\n--- MENU ---");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Exit");
                System.out.print("Choose your option between 1-4: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        hdfc.checkBalance();
                        break;
                    case 2:
                        System.out.print("Enter amount to deposit: ");
                        double dep = sc.nextDouble();
                        hdfc.deposit(dep);
                        break;
                    case 3:
                        System.out.print("Enter amount to withdraw: ");
                        double wd = sc.nextDouble();
                        hdfc.withdraw(wd);
                        break;
                    case 4:
                        System.out.println("Thank you for using HDFC NetBanking.");
                        sc.close();
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid option. Try again.");
                }
            } else {
                System.err.println("Invalid PIN. Access Denied.");
            }
        } else {
            System.err.println("Invalid Customer ID/Password.");
        }
        sc.close();
    }
}
