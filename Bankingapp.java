import java.lang.reflect.Array;
import java.util.*;

interface LoanService {
    void applyForLoan(double amount);
}

abstract class BankAccount {
    private int accountNumber;
    private String holdername;
    protected double balance;
    private String email;

    public BankAccount( int accountNumber, String holdername, double balance, String email) {
        this.accountNumber = accountNumber;
        this.holdername = holdername;
        this.balance = balance;
        this.email = email;
    }
    public int getAccountNumber() {
        return accountNumber;
    }
    public void deposite(double amount){
        if (amount>0){
            balance+=amount;
            System.out.println("Amount deposited: "+amount);
        }
    }
    public void withdraw(double amount){
        if (amount<=balance){
            balance-=amount;
            System.out.println("Amount withdrawn: "+amount);
        }
        else {
            System.out.println("Insufficient balance.");
        }
    }
    public void showdetails(){
        System.out.println("Account Number: "+accountNumber);
        System.out.println("Holder Name: "+holdername);
        System.out.println("Balance: "+balance);
        System.out.println("Email: "+email);
    }
    abstract void CalculateIntrest();
}

class SavingsAccount extends BankAccount{
    private double intrestRate = 5.0;

    public SavingsAccount(int accNo, String name, double balance, String email) {
        super(accNo, name, balance, email);
    }
    @Override
    void CalculateIntrest() {
        double intrest = balance * (intrestRate / 100);
        System.out.println("Intrest added: "+intrest);
    }
}

class CurrentAccount extends BankAccount {
    private double overdraftLimit = 10000;

    public CurrentAccount(int accNo, String name, double balance, String email) {
        super(accNo, name, balance, email);
    }
    @Override
    public void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Overdraft limit exceeded.");
        }
    }
    @Override
    void CalculateIntrest(){
        System.out.println("No intrest for current account.");

    }
    
}

class BankingApp {
    static ArrayList<BankAccount> accounts = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("===== Bank Menu =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Details");
            System.out.println("5. Apply Intrest");
            System.out.println("6. Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    showDetails();
                    break;
                case 5:
                    ApplyIntrest();
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    public static void createAccount() {

        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        int choice = scanner.nextInt();
        
        System.out.println("Enter account number : ");
        int accNo = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Name : ");
        String name = scanner.nextLine();

        System.out.println("Enter Email : ");
        String email = scanner.nextLine();
        if(!email.matches("^[a-zA-Z0_9+_.-]@[a-zA-Z0_9.-]+$") ) {
            System.out.println("Invalid email");
            return;
        }
        scanner.nextLine();

        System.out.println("Enter Balance : ");
        double balance = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Enter Account Type : ");
        String accountType = scanner.nextLine();
        scanner.nextLine();

        if (choice==1) {
            accounts.add(new SavingsAccount(accNo, name, balance, email));
        } else if (choice==2) {
            accounts.add(new CurrentAccount(accNo, name, balance, email));
        }
        else {
            System.out.println("Invalid choice");
            return;
        }
        System.out.println("Account created successfully");    
    }
    static BankAccount findAccount(int accNo) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == accNo) {
                return account;
            }
        }
        return null;
    }

    static void deposite() {
        System.out.println("Enter account number : ");
        int accNo = scanner.nextInt();
        BankAccount account = findAccount(accNo);
        if (account == null) {
            System.out.println("Account not found.");
        }
         System.out.println("Enter amount to deposit : ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        account.deposite(amount);
        System.out.println("Amount deposited successfully.");
     }
     static void withdraw() {
        System.out.println("Enter account number : ");
        int accNo = scanner.nextInt();
        BankAccount account = findAccount(accNo);
        if (account == null) {
            System.out.println("Account not found.");
        }
         System.out.println("Enter amount to withdraw : ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        account.withdraw(amount);
        System.out.println("Amount withdrawn successfully.");
     }

    }




