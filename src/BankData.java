import java.io.*;
import java.util.ArrayList;

public class BankData {
    static void saveAccounts(ArrayList<BankAccount> accounts) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("bankdata.txt"))) {
            for(BankAccount acc: accounts) {
                writer.write(
                            acc.accountName + ", " +
                                acc.accountNumber + ", " +
                                acc.accountType + ", " +
                                acc.accountPin + ", " +
                                acc.balance + ", ₦"
                );
                writer.newLine();
            }
        }
        catch(IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    static ArrayList <BankAccount> loadAccounts() {

        ArrayList <BankAccount> accounts = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader("bankdata.txt"))) {
            String line;

            //reading the bankdata file
            while((line = reader.readLine()) != null) {
                String[] data = line.split(", ");
                BankAccount acc = new BankAccount();
                acc.accountName = data[0];
                acc.accountNumber = Long.parseLong(data[1]);
                acc.accountType = data[2];
                acc.accountPin = data[3];
                acc.balance = Double.parseDouble(data[4]);

                accounts.add(acc);
            }

        }
        catch (IOException e) {
            System.out.println("No previous account data found, starting fresh...");
        }
        return accounts;
    }

}
