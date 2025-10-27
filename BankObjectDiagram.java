public class BankObjectDiagram {
    public static void main(String[] args) {
 
        Bank bank = new Bank("Global Bank");


        Account acc1 = new Account(101, 5000);
        Account acc2 = new Account(102, 8000);

    
        Customer cust1 = new Customer("Alice", acc1);
        Customer cust2 = new Customer("Bob", acc2);

       
        bank.associateCustomer(cust1);
        bank.associateCustomer(cust2);

        System.out.println("Runtime Object Links:");
        cust1.showDetails();
        cust2.showDetails();
    }
}
