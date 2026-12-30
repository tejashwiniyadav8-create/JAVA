
class BankAccount {

    // Private fields
    private String accountHolder;
    private double balance;

    // Constructor
    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    // Accessor (Getter)
    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    // Mutator (Setter)
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative!");
        }
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        BankAccount account =
            new BankAccount("Teja", 1000);

        System.out.println("Initial Balance: "
            + account.getBalance());

        // Test 1: Deposit
        account.deposit(500);
        System.out.println("After Deposit: "
            + account.getBalance());

        // Test 2: Withdraw
        account.withdraw(200);
        System.out.println("After Withdraw: "
            + account.getBalance());

        // Test 3: Negative balance
        account.setBalance(-500);
        System.out.println("After Negative Setter: "
            + account.getBalance());

        // Test 4: Withdraw more than balance
        account.withdraw(2000);
        System.out.println("Final Balance: "
            + account.getBalance());

        // Test 5: Direct access is not allowed
        // account.balance = -100;
        // This gives compilation error because balance is private.
    }
}
