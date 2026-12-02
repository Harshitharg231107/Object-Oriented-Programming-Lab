package Reports;
import Transaction.Account;
public class TransactionReport{
    public void generateReport(Account a){
        System.out.println("\nTransaction Report");
        System.out.println("Account Number: "+a.accountNumber);
        System.out.println("Current Balance: Rs. "+a.balance);
    }
}