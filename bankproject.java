import java.util.Scanner;

class CustomerAccount {

    private int accId;
    private String customerName;
    private double amount;

    CustomerAccount(int id, String name, double initialAmount) {
        accId = id;
        customerName = name;
        amount = initialAmount;
    }

    void addMoney(double value) {
        if (value <= 0) {
            System.out.println("Please enter a valid amount.");
            return;
        }

        amount = amount + value;
        System.out.println("Money added successfully.");
    }

    void removeMoney(double value) {
        if (value <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (value > amount) {
            System.out.println("Not enough money in the account.");
        } else {
            amount = amount - value;
            System.out.println("Withdrawal completed.");
        }
    }

    void showAmount() {
        System.out.println("Available balance: Rs. " + amount);
    }

    void showAccount() {
        System.out.println("\nAccount ID: " + accId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Balance: Rs. " + amount);
    }
}

public class bankproject {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        CustomerAccount first = new CustomerAccount(201, "Aman", 7500);
        CustomerAccount second = new CustomerAccount(202, "Rohit", 12000);

        CustomerAccount current = null;

        do {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Aman Account");
            System.out.println("2. Rohit Account");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int option = input.nextInt();

            if (option == 3) {
                break;
            }

            if (option == 1) {
                current = first;
            } else if (option == 2) {
                current = second;
            } else {
                System.out.println("Wrong choice.");
                continue;
            }

            int action;

            do {
                System.out.println("\n--- ACCOUNT OPERATIONS ---");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Balance");
                System.out.println("4. Account Details");
                System.out.println("5. Return");
                System.out.print("Select operation: ");

                action = input.nextInt();

                switch (action) {

                    case 1:
                        System.out.print("Amount to deposit: ");
                        current.addMoney(input.nextDouble());
                        break;

                    case 2:
                        System.out.print("Amount to withdraw: ");
                        current.removeMoney(input.nextDouble());
                        break;

                    case 3:
                        current.showAmount();
                        break;

                    case 4:
                        current.showAccount();
                        break;

                    case 5:
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

            } while (action != 5);

        } while (true);

        System.out.println("Bank system closed.");
        input.close();
    }
}
