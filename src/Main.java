
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static Bank bank = new Bank();

    private static Admin admin = new Admin(bank);

    private static BankOperations operations =
            new BankOperations();

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   WELCOME TO JAVA BANK");
        System.out.println("=================================");

        while (true) {

            System.out.println("\n1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    adminLogin();
                    break;

                case 2:
                    customerLogin();
                    break;

                case 3:
                    System.out.println("Thank you for using Java Bank!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ================= ADMIN LOGIN =================

    private static void adminLogin() {

        System.out.print("Enter Admin Username: ");
        String username = scanner.nextLine();

        System.out.print("Enter Admin Password: ");
        String password = scanner.nextLine();

        if (admin.login(username, password)) {

            System.out.println("\nAdmin Login Successful!");

            adminMenu();

        } else {
            System.out.println("Invalid admin credentials!");
        }
    }

    // ================= ADMIN MENU =================

    private static void adminMenu() {

        while (true) {

            System.out.println("\n===== ADMIN DASHBOARD =====");
            System.out.println("1. Create Customer Account");
            System.out.println("2. View All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Close Account");
            System.out.println("5. Logout");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    createAccount();
                    break;

                case 2:
                    admin.viewAllAccounts();
                    break;

                case 3:
                    long searchNumber =
                            readLong("Enter Account Number: ");

                    admin.searchAccount(searchNumber);
                    break;

                case 4:
                    long deleteNumber =
                            readLong("Enter Account Number: ");

                    admin.closeAccount(deleteNumber);
                    break;

                case 5:
                    System.out.println("Admin logged out.");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ================= CREATE ACCOUNT =================

    private static void createAccount() {

        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Customer name cannot be empty.");
            return;
        }

        System.out.print("Set a 4-digit PIN: ");
        String pin = scanner.nextLine();

        if (!pin.matches("\\d{4}")) {
            System.out.println("PIN must contain exactly 4 digits.");
            return;
        }

        double initialBalance =
                readDouble("Enter Initial Deposit: ");

        if (initialBalance < 0) {
            System.out.println("Initial deposit cannot be negative.");
            return;
        }

        admin.createCustomerAccount(name, pin, initialBalance);
    }

    // ================= CUSTOMER LOGIN =================

    private static void customerLogin() {

        long accountNumber =
                readLong("Enter Account Number: ");

        System.out.print("Enter your PIN: ");
        String pin = scanner.nextLine();

        Account account = bank.getAccount(accountNumber);

        if (account != null && account.validatePin(pin)) {

            System.out.println("\nLogin Successful!");
            System.out.println("Welcome, " + account.getCustomerName());

            customerMenu(account);

        } else {
            System.out.println("Invalid account number or PIN!");
        }
    }

    // ================= CUSTOMER MENU =================

    private static void customerMenu(Account account) {

        while (true) {

            System.out.println("\n===== CUSTOMER DASHBOARD =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. View Transaction History");
            System.out.println("6. View Account Details");
            System.out.println("7. Logout");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    operations.viewBalance(account);
                    break;

                case 2:
                    double depositAmount =
                            readDouble("Enter Deposit Amount: ");

                    operations.deposit(account, depositAmount);
                    break;

                case 3:
                    double withdrawAmount =
                            readDouble("Enter Withdrawal Amount: ");

                    operations.withdraw(account, withdrawAmount);
                    break;

                case 4:
                    long receiverNumber =
                            readLong("Enter Receiver Account Number: ");

                    Account receiver = bank.getAccount(receiverNumber);

                    if (receiver == null) {
                        System.out.println("Receiver account not found.");
                        break;
                    }

                    double transferAmount =
                            readDouble("Enter Transfer Amount: ");

                    operations.transfer(
                            account, receiver, transferAmount
                    );
                    break;

                case 5:
                    operations.viewTransactionHistory(account);
                    break;

                case 6:
                    account.displayAccountDetails();
                    break;

                case 7:
                    System.out.println("Customer logged out.");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ================= INPUT HELPERS =================

    private static int readInt(String message) {

        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static long readLong(String message) {

        while (true) {
            try {
                System.out.print(message);
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid account number.");
            }
        }
    }

    private static double readDouble(String message) {

        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(scanner.nextLine().trim());

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.println("Please enter a valid amount.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
