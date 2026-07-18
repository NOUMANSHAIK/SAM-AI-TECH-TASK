 import java.util.Scanner;

    public class Task3_ATMInterface
    {
        private static double balance = 100000.0; // starting balance

        public static void main(String[] args)
        {
            Scanner sc = new Scanner(System.in);
            int choice;

            do
            {
                System.out.println("\n===== ATM Menu =====");
                System.out.println("1. Withdraw");
                System.out.println("2. Deposit");
                System.out.println("3. Check Balance");
                System.out.println("4. Exit");
                System.out.print("Choose an option: ");
                choice = sc.nextInt();

                switch (choice)
                {
                    case 1:
                        withdraw(sc);
                        break;
                    case 2:
                        deposit(sc);
                        break;
                    case 3:
                        checkBalance();
                        break;
                    case 4:
                        System.out.println("Thank you for using the ATM. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            }
            while (choice != 4);

            sc.close();
        }

        private static void withdraw(Scanner sc)
        {
            System.out.print("Enter amount to withdraw: ");
            double amount = sc.nextDouble();

            if (amount <= 0)
            {
                System.out.println("Invalid amount.");
            }
            else if (amount > balance)
            {
                System.out.println("Insufficient balance!");
            }
            else
            {
                balance -= amount;
                System.out.println("Withdrawal successful. New balance: " + balance);
            }
        }

        private static void deposit(Scanner sc)
        {
            System.out.print("Enter amount to deposit: ");
            double amount = sc.nextDouble();

            if (amount <= 0)
            {
                System.out.println("Invalid amount.");
            }
            else
            {
                balance += amount;
                System.out.println("Deposit successful. New balance: " + balance);
            }
        }

        private static void checkBalance()
        {
            System.out.println("Current balance: " + balance);
        }
    }

