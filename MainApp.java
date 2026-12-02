import transaction.Account;
import reports.TransactionReport;
public class MainApp{
    public static void main(String[] args){
        Account a=new Account(101,5000);
        System.out.println("Initial Balance: Rs. "+a.balance);
        a.deposit(2000);
        a.withdraw(1500);
        TransactionReport r=new TransactionReport();
        r.generateReport(a);
    }
