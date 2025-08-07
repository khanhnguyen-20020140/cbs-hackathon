package com.raven.springbootmanytomany.decorators;

// Custom exception for insufficient funds
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

// Custom exception for invalid account details
class InvalidAccountException extends Exception {
    public InvalidAccountException(String message) {
        super(message);
    }
}

class BankService {
    private double accountBalance = 1000.00;

    // Method to simulate withdrawal
    public void withdraw(String accountNumber, double amount) throws InsufficientFundsException, InvalidAccountException {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new InvalidAccountException("Account number is invalid or missing.");
        }
        if (amount > accountBalance) {
            throw new InsufficientFundsException("Insufficient funds for withdrawal.");
        }
        accountBalance -= amount;
        System.out.println("Withdrawal successful. Remaining balance: " + accountBalance);
    }

    public void withdrawWithHandleExeption() {
        try{
           int a = 100/0;
        }
        catch (Exception e){
            e.printStackTrace();
        }

    }
}


public class TestException {
    public static void main(String[] args) {
        BankService bankService = new BankService();

        try {
            // Attempt to withdraw money with a valid account but insufficient funds
            bankService.withdraw("123456789", 2000);
        } catch (InsufficientFundsException | InvalidAccountException e) {
            throw new RuntimeException(e);
        }

        try {
            // Attempt to withdraw with an invalid account
            bankService.withdraw("", 500);
        } catch (InsufficientFundsException e) {
            e.printStackTrace();
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidAccountException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            // Successful withdrawal
            bankService.withdraw("123456789", 500);
        } catch (InsufficientFundsException | InvalidAccountException e) {
            System.out.println("Error: " + e.getMessage());
        }
        bankService.withdrawWithHandleExeption();

    }
}
