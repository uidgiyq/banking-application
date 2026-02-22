import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n Bank Management System");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Set 4-digit PIN: ");
                    int pin = sc.nextInt();
                    bank.createAccount(name, pin);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    System.out.print("Enter PIN: ");
                    int loginPin = sc.nextInt();

                    Account acc = bank.authenticate(accNo, loginPin);
                    if (acc == null) {
                        System.out.println(" Invalid credentials");
                        break;
                    }

                    while (true) {
                        System.out.println("\n1. Deposit");
                        System.out.println("2. Withdraw");
                        System.out.println("3. Check Balance");
                        System.out.println("4. Transaction History");
                        System.out.println("5. Logout");
                        System.out.print("Choose option: ");

                        int op = sc.nextInt();

                        if (op == 5) break;

                        switch (op) {
                            case 1:
                                System.out.print("Enter amount: ");
                                acc.deposit(sc.nextDouble());
                                break;
                            case 2:
                                System.out.print("Enter amount: ");
                                acc.withdraw(sc.nextDouble());
                                break;
                            case 3:
                                System.out.println(" Balance: ₹" + acc.getBalance());
                                break;
                            case 4:
                                acc.showTransactions();
                                break;
                            default:
                                System.out.println("Invalid option");
                        }
                    }
                    break;

                case 3:
                    System.out.println("Thank you for using our bank!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}