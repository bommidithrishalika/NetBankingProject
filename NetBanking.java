package com.vr.netbanking_pwdvalidation;

public class NetBanking {
    private String accountHolderName;
    private double balance = 20000.0; // Initial balance
    private String customerId;
    private char[] password;

    public NetBanking(String accountHolderName, String customerId, char[] password) {
        this.accountHolderName = accountHolderName;
        this.customerId = customerId;
        this.password = password;
    }

    // Compares entered password with the stored password.
    public boolean validatePassword(char[] enteredPassword) {
        if (enteredPassword == null || enteredPassword.length != password.length) return false;
        for (int i = 0; i < password.length; i++) {
            if (enteredPassword[i] != password[i]) return false;
        }
        return true;
    }

    // To get holder name
    public String getAccountHolderName() {
        return accountHolderName;
    }

    // Validates password rules:
    // Must contain at least one uppercase, one lowercase, one digit, and one special character.
    public boolean validatePasswordRules(char[] enteredPassword) {
        if (enteredPassword == null) return false;
        boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;
        String specials = "@#$%!&";
        for (char ch : enteredPassword) {
            if (Character.isUpperCase(ch)) hasUpper = true;
            else if (Character.isLowerCase(ch)) hasLower = true;
            else if (Character.isDigit(ch)) hasDigit = true;
            else if (specials.indexOf(ch) >= 0) hasSpecial = true;
        }
        return hasUpper && hasLower && hasDigit && hasSpecial;
    }

    // Validates if customer ID and password match with stored credentials and password rules.
    public boolean validateCustomer(String id, char[] pwd) {
        return customerId.equals(id) && validatePassword(pwd) && validatePasswordRules(pwd);
    }

    // Displays the current available balance.
    public void checkBalance() {
        System.out.println("Available Balance: " + balance);
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("After deposit your balance: " + balance);
        } else {
            System.err.println("Zero or negative amount can't be deposited");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("After withdraw your balance: ₹ " + balance);
        } else {
            System.err.println("Insufficient balance or invalid amount");
        }
    }
}
