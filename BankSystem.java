class Account {
    private int accountNumber;
    private double balance;

    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + ", New Balance: " + balance);
    }

    public void withdraw(double amount) {
        if(amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ", Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public double getBalance() {
        return balance;
    }

    public String toString() {
        return "Account#" + accountNumber + ", Balance=" + balance;
    }
}

class Customer {
    private String name;
    private Account account; // Aggregation

    public Customer(String name, Account account) {
        this.name = name;
        this.account = account;
    }

    public void showDetails() {
        System.out.println("Customer: " + name + ", " + account);
    }
}

class Bank {
    private String bankName;

    public Bank(String bankName) {
        this.bankName = bankName;
    }

    public void associateCustomer(Customer c) {
        System.out.println("Bank " + bankName + " has customer: " + c);
    }
}

public class BankSystem {
    public static void main(String[] args) {
        Account acc1 = new Account(101, 5000);
        Customer cust1 = new Customer("Alice", acc1);

        Bank bank = new Bank("Global Bank");
        bank.associateCustomer(cust1);

        cust1.showDetails();
        acc1.deposit(2000);
        acc1.withdraw(1500);
    }
}

