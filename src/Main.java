import java.util.Scanner;

class Bank {
    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    Bank(String bankName,
            int userId,
            String userName,
            long accountNumber,
            String accountType,
            double balance) {
        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    public void displayBankDetails() {
        System.out.println("Bank Name: " + bankName);

    }

    void displayUserDetails() {
        System.out.println("User Id: " + userId);
        System.out.println("User Name: " + userName);

    }

    void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);

    }

    String createAccountSummary() {
        String accountSummary = "Bank Name: " + bankName + "\nUser Id: " + userId + "\nUser Name: " + userName
                + "\nAccount Number: " + accountNumber + "\nAccount Type: " + accountType + "\nBalance: " + balance;
        return accountSummary;
    }

    boolean hasMinimumBalance(double minimumBalance) {
        boolean result;
        if (balance >= minimumBalance) {
            result = true;
        } else {
            result = false;
        }
        return result;
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Bank name: ");
        String bankName = sc.nextLine();
        System.out.print("Enter your User id: ");
        int userId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your User name: ");
        String userName = sc.nextLine();
        System.out.print("Enter your Account number: ");
        long accountNumber = sc.nextLong();
        sc.nextLine();
        System.out.print("Enter your Account type: ");
        String accountType = sc.nextLine();
        System.out.print("Enter your Balance: ");
        double balance = sc.nextDouble();
        Bank b = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        b.displayBankDetails();
        b.displayUserDetails();
        b.displayAccountDetails();
        System.out.println("Account Summary: " + b.createAccountSummary());
        System.out.println("Minimum balance: " + b.hasMinimumBalance(balance));
    }
}