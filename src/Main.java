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

    boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        } else {
            return false;
        }
    }

    boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        } else {
            return false;
        }
    }

    double checkBalance() {
        return balance;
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
        int choice;
        do {
            System.out.println("1.Display Complete Details ");
            System.out.println("2. Deposit Amount");
            System.out.println("3D. Withdraw Account");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Summary");
            System.out.println("6. Check Minimum Balance");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    b.displayBankDetails();
                    b.displayUserDetails();
                    b.displayAccountDetails();
                    break;
                case 2:
                    System.out.println("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();
                    b.deposit(depositAmount);
                    System.out.println("Amount " + b.checkBalance());
                    break;
                case 3:
                    System.out.println("Enter withdraw amount: ");
                    double withdrawAmount = sc.nextDouble();
                    b.withdraw(withdrawAmount);
                    System.out.println("Amount: " + b.checkBalance());
                    break;
                case 4:
                    b.checkBalance();
                    System.out.println("Balance: " + b.checkBalance());
                    break;
                case 5:
                    b.createAccountSummary();
                    System.out.println("Account Summary: " + b.createAccountSummary());
                    break;
                case 6:
                    b.hasMinimumBalance(balance);
                    if (b.hasMinimumBalance(balance)) {
                        System.out.println("Minimum Balance is Maintained");
                    } else {
                        System.out.println("Minimum Balance is Not Maintained");
                    }
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        } while (choice != 0);
    }
}