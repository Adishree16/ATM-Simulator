
public class BankOperations {

    public void deposit(Account account, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }

        account.deposit(amount);

        Transaction transaction = new Transaction(
                "DEPOSIT",
                amount,
                "Money deposited successfully"
        );

        account.addTransaction(transaction);

        System.out.println("Deposit successful!");
        System.out.printf("Updated Balance: Rs. %.2f%n",
                account.getBalance());
    }

    public void withdraw(Account account, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }

        if (!account.withdraw(amount)) {
            System.out.println("Insufficient balance!");
            return;
        }

        Transaction transaction = new Transaction(
                "WITHDRAWAL",
                amount,
                "Money withdrawn successfully"
        );

        account.addTransaction(transaction);

        System.out.println("Withdrawal successful!");
        System.out.printf("Remaining Balance: Rs. %.2f%n",
                account.getBalance());
    }

    public void transfer(Account sender, Account receiver,
                         double amount) {

        if (amount <= 0) {
            System.out.println("Invalid transfer amount.");
            return;
        }

        if (sender == receiver) {
            System.out.println("Cannot transfer to the same account.");
            return;
        }

        if (amount > sender.getBalance()) {
            System.out.println("Insufficient balance!");
            return;
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        sender.addTransaction(new Transaction(
                "TRANSFER",
                amount,
                "Transferred to account " + receiver.getAccountNumber()
        ));

        receiver.addTransaction(new Transaction(
                "RECEIVED",
                amount,
                "Received from account " + sender.getAccountNumber()
        ));

        System.out.println("Money transferred successfully!");
    }

    public void viewBalance(Account account) {

        System.out.printf("Available Balance: Rs. %.2f%n",
                account.getBalance());
    }

    public void viewTransactionHistory(Account account) {

        if (account.getTransactions().isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n===== TRANSACTION HISTORY =====");

        for (Transaction transaction : account.getTransactions()) {
            transaction.displayTransaction();
        }
    }
}
