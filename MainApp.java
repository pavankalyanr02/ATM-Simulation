import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Bank Management System ---");
            System.out.println("1. Create Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();

                    Account acc = new Account(name, bal);
                    BankDAO.createAccount(acc);
                    break;

                case 2:
                    BankDAO.viewAccounts();
                    break;

                case 3:
                    System.out.print("Enter Account No: ");
                    int dAcc = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double damt = sc.nextDouble();
                    BankDAO.deposit(dAcc, damt);
                    break;

                case 4:
                    System.out.print("Enter Account No: ");
                    int wAcc = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double wamt = sc.nextDouble();
                    BankDAO.withdraw(wAcc, wamt);
                    break;

                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);
            }
        }
    }
}