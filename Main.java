import java.util.InputMismatchException;
import java.util.Scanner;

// Custom Exception para sa kakulangan ng balanse
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

// Bank Account Class
class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String number, String holder, double balance) {
        this.accountNumber = number;
        this.accountHolder = holder;
        this.balance = balance;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit Method
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Ang halaga ng ide-deposit ay dapat mas mataas sa 0!");
        }
        balance += amount;
    }

    // Withdraw Method
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Ang halaga ng wini-withdraw ay dapat mas mataas sa 0!");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Kulang ang iyong balanse para sa transaksyong ito!");
        }
        balance -= amount;
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BankAccount account = new BankAccount("1000", "Juan Dela Cruz", 2500.00);

        int choice = 0;

        System.out.println("=== MALIGAYAG PAGDATING SA BANKING SYSTEM ===");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Account Holder : " + account.getAccountHolder());

        // Gumamit ng do-while loop para tuloy-tuloy ang transaksyon hangga't gustuhin ng user
        do {
            System.out.println("\n----------------------------------");
            System.out.printf("Kasalukuyang Balanse: $%.2f%n", account.getBalance());
            System.out.println("----------------------------------");
            System.out.println("[1] Mag-deposit");
            System.out.println("[2] Mag-withdraw");
            System.out.println("[3] Tingnan ang Balanse");
            System.out.println("[4] Lumabas (Exit)");
            System.out.print("Pumili ng transaksyon (1-4): ");

            try {
                choice = input.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Ilagay ang halaga na ide-deposit: $");
                        double depositAmount = input.nextDouble();
                        account.deposit(depositAmount);
                        System.out.println("Tagumpay! Nadagdagan ang iyong balanse.");
                        break;

                    case 2:
                        System.out.print("Ilagay ang halaga na wini-withdraw: $");
                        double withdrawAmount = input.nextDouble();
                        account.withdraw(withdrawAmount);
                        System.out.println("Tagumpay! Nabawasan ang iyong balanse.");
                        break;

                    case 3:
                        // Ipinapakita lamang ang balanse
                        break;

                    case 4:
                        System.out.println("\nSalamat sa paggamit ng aming sistema. Paalam!");
                        break;

                    default:
                        System.out.println("Kamalian: Mangyaring pumili lamang sa pagitan ng 1 hanggang 4.");
                }

            } catch (InsufficientFundsException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Mangyaring maglagay ng tamang numero.");
                input.next(); // I-clear ang invalid input sa scanner
            }

        } while (choice != 4);

        input.close();
    }
}