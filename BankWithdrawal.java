import java.util.Scanner;

public class BankWithdrawal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double balance = 1000.0;  // initial balance
        System.out.println("Welcome! Your current balance is: ₹" + balance);
        System.out.print("Enter amount to withdraw: ");

        try {
            String input = scanner.nextLine();
            double amount = Double.parseDouble(input);

            if (amount < 0) {
                System.out.println("Error: Withdrawal amount cannot be negative.");
            } else if (amount > balance) {
                System.out.println("Error: Insufficient balance. You only have ₹" + balance + ".");
            } else {
                balance -= amount;
                System.out.println("Withdrawal successful! New balance: ₹" + balance);
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input. Please enter a valid numeric amount.");
        }

        scanner.close();
    }
}
