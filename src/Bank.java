
import java.util.HashMap;
import java.util.Map;

public class Bank {

    private Map<Long, Account> accounts;

    private long nextAccountNumber = 100001;

    public Bank() {
        accounts = new HashMap<>();
    }

    public Account createAccount(String name, String pin,
                                 double initialBalance) {

        long accountNumber = nextAccountNumber++;

        Account account = new Account(
                accountNumber,
                name,
                pin,
                initialBalance
        );

        accounts.put(accountNumber, account);

        return account;
    }

    public Account getAccount(long accountNumber) {
        return accounts.get(accountNumber);
    }

    public boolean deleteAccount(long accountNumber) {

        Account account = accounts.get(accountNumber);

        if (account == null || account.getBalance() != 0) {
            return false;
        }

        accounts.remove(accountNumber);
        return true;
    }

    public void viewAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        System.out.println("\n===== ALL BANK ACCOUNTS =====");

        for (Account account : accounts.values()) {
            account.displayAccountDetails();
        }
    }

    public boolean isEmpty() {
        return accounts.isEmpty();
    }
}
