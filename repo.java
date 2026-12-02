package reports;
import transaction.accounts;
public class repo {
    public void generateReport(accounts acc){
        System.out.println("---Report---");
        System.out.println("Account Number:"+acc.accountNumber);
        System.out.println("Balance:"+acc.balance);
    }
}