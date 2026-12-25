package vinoth;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Collections
        ArrayList<Account> accounts = new ArrayList<>();
        HashSet<Long> accountNumbers = new HashSet<>();
        HashMap<Long, Account> accountMap = new HashMap<>();

        // Initial five accounts
        Account a1 = new Account(101L, "Arun", "SBI", "Coimbatore", 25000);
        Account a2 = new Account(102L, "Priya", "IOB", "Chennai", 35000);
        Account a3 = new Account(103L, "Kumar", "HDFC", "Madurai", 15000);
        Account a4 = new Account(104L, "Ravi", "ICICI", "Salem", 45000);
        Account a5 = new Account(105L, "Divya", "SBI", "Hosur", 18000);

        // Add accounts to all collections
        accounts.add(a1);
        accounts.add(a2);
        accounts.add(a3);
        accounts.add(a4);
        accounts.add(a5);

        for (Account a : accounts) {
            accountNumbers.add(a.getAccno());
            accountMap.put(a.getAccno(), a);
        }

        int choice;

        do {

            System.out.println("\n===== BANK ACCOUNT MANAGEMENT =====");
            System.out.println("1. Register Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Fund Transfer");
            System.out.println("7. View Transaction History");
            System.out.println("8. Display Accounts by Balance");
            System.out.println("9. Delete Account");
            System.out.println("10. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            switch (choice) {

            // Activity 1 and 2 - Register Account
            case 1:

                System.out.println("Enter Account Number:");
                long accno = sc.nextLong();

                if (accountNumbers.contains(accno)) {
                    System.out.println("Account already exists");
                } else {

                    sc.nextLine();

                    System.out.println("Enter Name:");
                    String name = sc.nextLine();

                    System.out.println("Enter Bank Name:");
                    String bank = sc.nextLine();

                    System.out.println("Enter Branch:");
                    String branch = sc.nextLine();

                    System.out.println("Enter Opening Balance:");
                    double balance = sc.nextDouble();

                    if (balance < 0) {
                        System.out.println("Invalid opening balance");
                    } else {

                        Account newAccount = new Account(
                            accno, name, bank, branch, balance
                        );

                        accounts.add(newAccount);
                        accountNumbers.add(accno);
                        accountMap.put(accno, newAccount);

                        System.out.println("Account registered successfully");
                    }
                }
                break;

            // Activity 1 - Display All Accounts
            case 2:

                if (accounts.isEmpty()) {
                    System.out.println("No accounts available");
                } else {

                    for (Account a : accounts) {
                        a.displayAccount();
                        System.out.println("--------------------");
                    }

                    System.out.println("Total Accounts: " + accounts.size());
                }
                break;

            // Activity 3 - Search Account
            case 3:

                System.out.println("Enter Account Number:");
                long searchNo = sc.nextLong();

                if (accountMap.containsKey(searchNo)) {

                    Account found = accountMap.get(searchNo);

                    System.out.println("Account Found!");
                    found.displayAccount();

                } else {
                    System.out.println("Account not found");
                }
                break;

            // Deposit
            case 4:

                System.out.println("Enter Account Number:");
                long depositNo = sc.nextLong();

                if (accountMap.containsKey(depositNo)) {

                    System.out.println("Enter Deposit Amount:");
                    double amount = sc.nextDouble();

                    accountMap.get(depositNo).deposit(amount);

                } else {
                    System.out.println("Account not found");
                }
                break;

            // Withdrawal
            case 5:

                System.out.println("Enter Account Number:");
                long withdrawNo = sc.nextLong();

                if (accountMap.containsKey(withdrawNo)) {

                    System.out.println("Enter Withdrawal Amount:");
                    double amount = sc.nextDouble();

                    accountMap.get(withdrawNo).withdraw(amount);

                } else {
                    System.out.println("Account not found");
                }
                break;

            // Activity 5 - Fund Transfer
            case 6:

                System.out.println("Enter Sender Account Number:");
                long senderNo = sc.nextLong();

                System.out.println("Enter Receiver Account Number:");
                long receiverNo = sc.nextLong();

                System.out.println("Enter Transfer Amount:");
                double transferAmount = sc.nextDouble();

                if (!accountMap.containsKey(senderNo) ||
                    !accountMap.containsKey(receiverNo)) {

                    System.out.println("Sender or Receiver account not found");

                } else if (senderNo == receiverNo) {

                    System.out.println("Cannot transfer to the same account");

                } else {

                    Account sender = accountMap.get(senderNo);
                    Account receiver = accountMap.get(receiverNo);

                    if (!sender.hasSufficientBalance(transferAmount)) {

                        System.out.println("Invalid amount or insufficient balance");

                    } else {

                        sender.debit(transferAmount);
                        receiver.credit(transferAmount);

                        System.out.println("Transfer successful!");
                        System.out.println("Sender Balance: " + sender.getBalance());
                        System.out.println("Receiver Balance: " + receiver.getBalance());
                    }
                }
                break;

            // Activity 4 - Transaction History
            case 7:

                System.out.println("Enter Account Number:");
                long transNo = sc.nextLong();

                if (accountMap.containsKey(transNo)) {

                    Account transAccount = accountMap.get(transNo);

                    System.out.println("1. Display All Transactions");
                    System.out.println("2. Display Last Five Transactions");

                    int transChoice = sc.nextInt();

                    if (transChoice == 1) {
                        transAccount.displayTransactions();
                    } else if (transChoice == 2) {
                        transAccount.displayLastFiveTransactions();
                    } else {
                        System.out.println("Invalid choice");
                    }

                } else {
                    System.out.println("Account not found");
                }
                break;

            // Display Accounts by Balance
            case 8:

                System.out.println("Accounts with balance greater than 20000:");

                for (Account a : accounts) {

                    if (a.getBalance() > 20000) {
                        a.displayAccount();
                        System.out.println("--------------------");
                    }
                }
                break;

            // Activity 3 - Delete Account
            case 9:

                System.out.println("Enter Account Number to Delete:");
                long deleteNo = sc.nextLong();

                if (accountMap.containsKey(deleteNo)) {

                    Account deleted = accountMap.remove(deleteNo);

                    accounts.remove(deleted);
                    accountNumbers.remove(deleteNo);

                    System.out.println("Account deleted successfully");

                } else {
                    System.out.println("Account not found");
                }
                break;

            case 10:

                System.out.println("Thank you for using Banking Application");
                break;

            default:
                System.out.println("Invalid choice");
            }

        } while (choice != 10);

        sc.close();
    }
}
