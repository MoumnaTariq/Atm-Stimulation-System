import java.util.Scanner;

public class atmmachine {

    private static int balance = 0;
    private static final int PIN = 1234;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean authenticated = false;

        // 🔐 PIN Authentication with 3 attempts
        for (int attempts = 3; attempts > 0; attempts--) {
            System.out.print("Enter PIN: ");
            int enteredPin = scanner.nextInt();

            if (enteredPin == PIN) {
                System.out.println("Login successful!");
                authenticated = true;
                break;
            } else {
                System.out.println("Wrong PIN! Attempts left: " + (attempts - 1));
            }
        }

        if (!authenticated) {
            System.out.println("Account locked due to multiple failed attempts.");
            return;
        }

        // 🧾 ATM Menu Loop
        while (true) {
            System.out.println("\n==== ATM Menu ====");
            System.out.println("1) Deposit");
            System.out.println("2) Withdraw");
            System.out.println("3) Check Balance");
            System.out.println("4) Exit");
            System.out.print("Choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    int depositAmount = scanner.nextInt();
                    deposit(depositAmount);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    int withdrawAmount = scanner.nextInt();
                    withdraw(withdrawAmount);
                    break;

                case 3:
                    checkBalance();
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option! Try again.");
                    continue;
            }

            if (choice == 4) break;
        }

        scanner.close();
    }

    // 💰 Deposit Method
    public static void deposit(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Try again.");
            return;
        }
        balance += amount;
        System.out.println("Deposit successful.");
    }

    // 💸 Withdraw Method
    public static void withdraw(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Try again.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }

    // 📊 Check Balance Method
    public static void checkBalance() {
        System.out.println("Your balance is: " + balance);
    }
}
