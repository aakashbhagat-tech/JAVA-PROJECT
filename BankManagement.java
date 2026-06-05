public class BankManagement {
    public static void main(String[] args) {

        // Create Bank Account with initial balance
        BankAccount account = new BankAccount(1000);

        System.out.println("Initial Balance: " + account.getBalance());

        // Deposit money
        account.deposit(500);

        // Withdraw money
        account.withdraw(300);

        // Display final balance
        System.out.println("Final Balance: " + account.getBalance());
    }
}
