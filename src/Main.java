import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Loading the accounts once the program starts and storing them in an accounts list
        ArrayList<BankAccount> accounts = BankData.loadAccounts();
        Scanner scanner = new Scanner(System.in);
        int serviceChoice;  //tells the program the service you wish to use

        //creating a variable that stores the user response to continue or discontinue using the app
        String continueApp = "yes";

        //declaring an empty object that will be used during bank account creation
        BankAccount newAccount = null;

        long accountNumber = 0;
        Boolean exit = false;

        while(continueApp.equals("yes")) {
            startMenu();

            try {
                System.out.printf("Please pick an option: ");
                int option = scanner.nextInt();

                if (option == 1) {
                    System.out.println("Creating new account, Please fill in your details");
                    newAccount = new BankAccount(); // initializing the newAccount Object
                    newAccount.balance = 0;
                    newAccount.createAccount();
                    BankData.saveAccounts(accounts); // saving data in the file for persistence
                    accounts.add(newAccount);
                    newAccount.displayAccountDetails();
                    System.out.println("\n********************************");
                    System.out.println("✅ Account created successfully!");
                }

                else if (option == 2) {
                    System.out.printf("Please enter you account number: ");
                    scanner.nextLine();  // clears the leftover new line
                    long accNumber = scanner.nextLong();
                    System.out.printf("Please enter your 4-digit pin: ");
                    String pin = scanner.next();
                    Boolean found = false;

                    //Finding your account in the database
                    for (BankAccount acc : accounts) {
                        if (acc.accountNumber == accNumber && acc.accountPin.equals(pin)) {
                            System.out.println("Log in Successful! Welcome back " + acc.accountName);
                            found = true;
                            newAccount = acc;

                            do {
                                showMenu();
                                System.out.printf("Please enter a number (1-7) to select a service: ");
                                serviceChoice = scanner.nextInt();

                                switch (serviceChoice) {
                                    case 1:
                                        if (newAccount != null) {
                                            newAccount.balance += newAccount.deposit();
                                            BankData.saveAccounts(accounts); // saving data in the file for persistence
                                        }
                                        else {
                                            System.out.println("*******************************s");
                                            System.out.println("Please create an account first!");
                                        }
                                        break;

                                    case 2:
                                        newAccount.balance -= newAccount.withDraw(newAccount.balance);
                                        BankData.saveAccounts(accounts); // saving data in the file for persistence
                                        break;

                                    case 3:
                                        if (newAccount != null && accounts.size() > 1) {
                                            newAccount.transferFunds(accounts);
                                            BankData.saveAccounts(accounts); // saving data in the file for persistence
                                        }
                                        else {
                                            System.out.println("***************************************");
                                            System.out.println("PLEASE CREATE AT LEAST TWO ACCOUNTS TO PERFORM A TRANSFER");
                                        }
                                        break;

                                    case 4:
                                        System.out.println("*****************");
                                        newAccount.checkBalance();
                                        break;

                                    case 5:
                                        System.out.println("*****************");
                                        newAccount.displayAccountDetails();
                                        break;

                                    case 6:
                                        System.out.print("Enter the account number you wish to close: ");
                                        long closeAccountNumber = scanner.nextLong();

                                        boolean accountFound = false;

                                        for (int i = 0; i < accounts.size(); i++) {
                                            if (accounts.get(i).accountNumber == closeAccountNumber) {
                                                System.out.println("******************************************");
                                                accounts.remove(i);
                                                BankData.saveAccounts(accounts); // saving data in the file for persistence
                                                System.out.println("Account Number: " + closeAccountNumber + " closed successfully!");
                                                accountFound = true;
                                                break;
                                            }
                                        }


                                        if (!accountFound) {
                                            System.out.println("******************************************");
                                            System.out.println("Account not found! Please check the account number.");
                                        }
                                        break;

                                    case 7:
                                        System.out.println("******************************************");
                                        System.out.println("Thank you for banking with Aptech Bank!");
                                        System.out.println("Goodbye!");
                                        continueApp = "no";
                                        exit = true;
                                        break;

                                    case 8:
                                        double totalFunds = getTotalBankFunds(accounts);
                                        System.out.printf("Total Money in APTECH BANK: ₦%.2f\n", totalFunds);
                                        break;

                                    default:
                                        System.out.println("Invalid option! Please enter a number between 1 and 7");
                                        break;
                                }
                            } while (!exit);
                        }
                    }
                    if (!found) {
                        System.out.println("ACCOUNT NOT FOUND! PLEASE CREATE AN ACCOUNT");
                    }

                }
                else {
                    System.out.println("INVALID INPUT. PLEASE ENTER NUMBER 1 OR 2!");

                }
            }
            catch(InputMismatchException e) {
                System.out.println("SOMETHING WENT WRONG, CHECK THE INPUTS");
                continueApp = "no";
            }
        }
    }

    static void showMenu() {
        System.out.println("\n**********************");
        System.out.println("1. Make a Deposit");
        System.out.println("2. Withdraw Funds");
        System.out.println("3. Transfer Funds");
        System.out.println("4. Check account balance");
        System.out.println("5. View account Details");
        System.out.println("6. Close an account");
        System.out.println("7. Exit the application");
        System.out.println("8. View Total Bank Funds");
    }
    static void startMenu () {
        System.out.println("**********************");
        System.out.println("WELCOME TO APTECH BANK");
        System.out.println("1. Create Account");
        System.out.println("2. Login");
    }

    static double getTotalBankFunds(ArrayList<BankAccount> accounts) {
        double total = 0;
        for (BankAccount acc : accounts) {
            total += acc.balance;
        }
        return total;
    }

}