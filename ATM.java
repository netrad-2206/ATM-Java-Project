import java.util.Scanner;

class ATM {

    double balance = 5000;

    // Withdrawal method
    void withdraw(double amount)
    throws InsufficientFundsException, InvalidAmountException {

        // Check invalid amount
        if (amount <= 0) {
            throw new InvalidAmountException(
                "Amount must be greater than zero!"
            );
        }

        // Check insufficient balance
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient balance!"
            );
        }

        // Withdraw money
        balance = balance - amount;

        System.out.println("Withdrawal successful!");
        System.out.println("Remaining balance: " + balance);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ATM atm = new ATM();

        System.out.println("===== WELCOME TO ATM =====");
        System.out.println("Available balance: " + atm.balance);

        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        try {
            atm.withdraw(amount);
        }

        catch (InvalidAmountException e) {
            System.out.println("Invalid Amount: " + e.getMessage());
        }

        catch (InsufficientFundsException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        }

        finally {
            System.out.println("Thank you for using ATM!");
        }

        sc.close();
    }
}