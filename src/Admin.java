
public class Admin {

    private final String username = "admin";
    private final String password = "admin123";

    private Bank bank;

    public Admin(Bank bank) {
        this.bank = bank;
    }

    public boolean login(String username, String password) {

        return this.username.equals(username)
                && this.password.equals(password);
    }

    public void createCustomerAccount(String name, String pin,
                                       double initialBalance) {

        Account account = bank.createAccount(
                name, pin, initialBalance
        );

        System.out.println("\nAccount created successfully!");
        account.displayAccountDetails();
    }

    public void viewAllAccounts() {
        bank.viewAllAccounts();
    }

    public void searchAccount(long accountNumber) {

        Account account = bank.getAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
        } else {
            account.displayAccountDetails();
        }
    }

    public void closeAccount(long accountNumber) {

        if (bank.deleteAccount(accountNumber)) {
            System.out.println("Account closed successfully.");
        } else {
            System.out.println(
                    "Unable to close account. Account may not exist "
                    + "or balance must be zero."
            );
        }
    }
}
