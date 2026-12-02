import transaction.accounts;
import reports.repo;
import java.util.*;
public class l4{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter account number:");
        String an=sc.nextLine();
        System.out.println("Enter opening balance:");
        int bal=sc.nextInt();
        accounts a=new accounts(an,bal);
        System.out.println("Enter amount to deposit:");
        int dep=sc.nextInt();
        a.deposit(dep);
        System.out.println("Enter amount to withdraw:");
        int wd=sc.nextInt();
        a.withdraw(wd);
        repo r=new repo();
        r.generateReport(a);
        System.out.println();
        System.out.println("Submitted by: Yash Chandra");
        System.out.println("USN: 1BM25CS318");
    }
}