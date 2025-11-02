import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BankAccount {
    Scanner scanner = new Scanner(System.in);

    // ATTRIBUTES
    String accountName;
    long accountNumber = 1000000000L + (long)(Math.random() * 9000000000L);
    String accountType;
    String accountPin;
    double balance;


    // METHODS

    void createAccount() {

        //Handling invalid account names errors
        while(true) {
            System.out.print("Please enter your account name: ");
            this.accountName = scanner.nextLine();

            if(accountName.matches("[a-zA-Z ]+")) {
                break;
            }
            else{
                System.out.println("INVALID NAME. PLEASE ENTER LETTERS ONLY");
            }
        }

        //Handling invalid account type errors
        while(true) {
            System.out.print("Please enter the account type (Savings/Current): ");
            this.accountType = scanner.next().toLowerCase();

            if(accountType.matches("savings") || accountType.matches("current")) {
                break;
            }
            else {
                System.out.println("INVALID ACCOUNT TYPE. PLEASE ENTER SAVINGS OR CURRENT");
            }
        }

        //Handling invalid account pins errors
        while(true) {
            System.out.print("Please enter A four-digit account pin: ");
            this.accountPin = scanner.next();

            if(accountPin.matches("\\d{4}")) {
                break;
            }
            else {
                System.out.println("INVALID PIN. PLEASE ENTER EXACTLY FOUR DIGITS");
            }
        }
    }

    void displayAccountDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Name: " + accountName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.printf("Current Balance: ₦%.2f\n", balance);
    }

    double deposit() {
        double amount;

        try {
            System.out.println("******************************************");
            System.out.print("Please enter the amount you wish to deposit: ");
            amount = scanner.nextDouble();

            if(amount > 0) {
                System.out.println("✅FUNDS DEPOSITED SUCCESSFULLY!");
                return amount;
            }
            else {
                System.out.println("******************************************");
                System.out.println("PLEASE ENTER A POSITIVE NON-ZERO AMOUNT!");
                return 0;
            }
        }
        catch(InputMismatchException e) {
            System.out.println("PLEASE ENTER A VALID AMOUNT");
        }
        return 0;
    }

    double withDraw(double balance) {
        double amount;
        try{
            System.out.println("******************************************");
            System.out.print("Please enter the amount you want to withdraw: ");
            amount = scanner.nextDouble();

            if(amount > balance) {
                System.out.println("******************************************");
                System.out.println("INSUFFICIENT FUNDS!");
                return 0;
            }
            else if(amount <= 0) {
                System.out.println("******************************************");
                System.out.println("AMOUNT CANNOT BE NEGATIVE OR ZERO");
                return 0;
            }
            else {
                System.out.println("✅TRANSACTION SUCCESSFUL!");
                return amount;
            }

        }
        catch(InputMismatchException e) {
            System.out.println("PLEASE ENTER A FIGURE AS THE AMOUNT");
            scanner.nextLine();
            return 0;
        }
    }

    void checkBalance() {
        System.out.printf("\nAvailable Balance: ₦%.2f", balance);
    }

    void transferFunds(ArrayList <BankAccount> accounts) {
        try {
            System.out.printf("Please enter the receiver's account number: ");
            long receiverAccountNumber = scanner.nextLong();

            // creating a receiver object used to store the receiver's account
            BankAccount receiverAccount = null;

            //finding the receiver
            for(BankAccount acc: accounts) {
                if(acc.accountNumber == receiverAccountNumber && this.accountNumber != receiverAccountNumber) {
                    System.out.println("Transferring funds to " + acc.accountName + " and account Number: " + acc.accountNumber + "....");
                    receiverAccount = acc;
                    break;
                }

            }

            if(receiverAccountNumber == this.accountNumber) {
                System.out.println("YOU CANNOT TRANSFER MONEY TO YOURSELF, USE THE DEPOSIT SERVICE!");
                return;
            }

            else if(receiverAccount == null) {
                System.out.println("*****************************");
                System.out.println("RECIVER'S ACCOUNT NOT FOUND!");
                return;
            }

            System.out.printf("Please enter the amount: ");
            double amount = scanner.nextDouble();

            if(amount <= 0) {
                System.out.println("*****************************");
                System.out.println("INVALID AMOUNT. PLEASE ENTER A POSITIVE NUMBER!");
                return;
            }
            else if(amount > this.balance) {
                System.out.println("*****************************");
                System.out.println("INSUFFICIENT FUNDS!");
                return;
            }

            //Perform transfer
            this.balance -= amount;
            receiverAccount.balance += amount;

            System.out.println("******************************************");
            System.out.println("✅ Transfer Successful!");
            System.out.printf("You transferred ₦%.2f to %s", amount, receiverAccount.accountName);
            System.out.printf("\nYour new balance is ₦%.2f\n", this.balance);
        }
        catch(InputMismatchException e) {
            System.out.println("PLEASE ENTER A VALID AMOUNT");
        }
    }

}
