
import java.util.*;

class BankSystem {

    HashMap<Integer, Account> accounts = new HashMap<>();
    Stack<Transaction> undoStack = new Stack<>();
    Queue<Integer> customerQueue = new LinkedList<>();
    PriorityQueue<Integer> vipQueue = new PriorityQueue<>();

    Scanner sc = new Scanner(System.in);

    public void createAccount() {

        System.out.print("Enter Account Number: ");
        int acc = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double bal = sc.nextDouble();

        Account account = new Account(acc, name, bal);

        accounts.put(acc, account);

        System.out.println("Account Created Successfully");
    }

    public void deposit() {

        System.out.print("Enter Account Number: ");
        int acc = sc.nextInt();

        Account account = accounts.get(acc);

        if(account == null) {
            System.out.println("Account not found");
            return;
        }

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        account.deposit(amount);

        undoStack.push(new Transaction(acc,"deposit",amount));

        System.out.println("Deposit Successful");
    }

    public void withdraw() {

        System.out.print("Enter Account Number: ");
        int acc = sc.nextInt();

        Account account = accounts.get(acc);

        if(account == null) {
            System.out.println("Account not found");
            return;
        }

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        account.withdraw(amount);

        undoStack.push(new Transaction(acc,"withdraw",amount));

        System.out.println("Withdrawal Successful");
    }

    public void searchAccount() {

        System.out.print("Enter Account Number: ");
        int acc = sc.nextInt();

        Account account = accounts.get(acc);

        if(account == null) {
            System.out.println("Account not found");
            return;
        }

        System.out.println("Name: " + account.name);
        System.out.println("Balance: " + account.balance);
    }

    public void transactionHistory(){

        System.out.print("Enter Account Number: ");
        int acc = sc.nextInt();

        Account account = accounts.get(acc);

        if(account == null){
            System.out.println("Account not found");
            return;
        }

        account.showTransactions();
    }

    public void undo(){

        if(undoStack.isEmpty()){
            System.out.println("Nothing to undo");
            return;
        }

        Transaction t = undoStack.pop();

        Account acc = accounts.get(t.accountNumber);

        if(t.type.equals("deposit")){
            acc.balance -= t.amount;
        }else{
            acc.balance += t.amount;
        }

        System.out.println("Last transaction undone");
    }

    public void addCustomerQueue(){

        System.out.print("Enter Account Number: ");
        int acc = sc.nextInt();

        customerQueue.add(acc);

        System.out.println("Customer added to queue");
    }

    public void serveCustomer(){

        if(customerQueue.isEmpty()){
            System.out.println("No customers in queue");
            return;
        }

        int acc = customerQueue.poll();

        System.out.println("Serving customer account: " + acc);
    }

    public void addVIP(){

        System.out.print("Enter VIP Account Number: ");
        int acc = sc.nextInt();

        vipQueue.add(acc);

        System.out.println("VIP customer added");
    }

    public void serveVIP(){

        if(vipQueue.isEmpty()){
            System.out.println("No VIP customers");
            return;
        }

        int acc = vipQueue.poll();

        System.out.println("Serving VIP account: " + acc);
    }
}
