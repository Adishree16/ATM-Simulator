
import java.util.ArrayList;
import java.util.List;

public class Account {

    private long accountNumber;
    private String customerName;
    private String pin;
    private double balance;

    private List<Transaction> transactions;

    public Account(long accountNumber, String customerName,
                   String pin, double initialBalance) {

        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.pin = pin;
        this.balance = initialBalance;

        this.transactions = new ArrayList<>();
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public boolean validatePin(String enteredPin) {
        return this.pin.equals(enteredPin);
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {

        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void displayAccountDetails() {

        System.out.println("\n----- ACCOUNT DETAILS -----");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Customer Name  : " + customerName);
        System.out.printf("Balance        : Rs. %.2f%n", balance);
    }
}
