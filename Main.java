
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankSystem bank = new BankSystem();

        while(true){

            System.out.println("\n--- BANKING SYSTEM ---");
            System.out.println("1 Create Account");
            System.out.println("2 Deposit");
            System.out.println("3 Withdraw");
            System.out.println("4 Search Account");
            System.out.println("5 Transaction History");
            System.out.println("6 Undo Last Transaction");
            System.out.println("7 Add Customer Queue");
            System.out.println("8 Serve Customer");
            System.out.println("9 Add VIP Customer");
            System.out.println("10 Serve VIP Customer");
            System.out.println("0 Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    bank.createAccount();
                    break;

                case 2:
                    bank.deposit();
                    break;

                case 3:
                    bank.withdraw();
                    break;

                case 4:
                    bank.searchAccount();
                    break;

                case 5:
                    bank.transactionHistory();
                    break;

                case 6:
                    bank.undo();
                    break;

                case 7:
                    bank.addCustomerQueue();
                    break;

                case 8:
                    bank.serveCustomer();
                    break;

                case 9:
                    bank.addVIP();
                    break;

                case 10:
                    bank.serveVIP();
                    break;

                case 0:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
