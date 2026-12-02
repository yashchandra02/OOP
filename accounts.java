package transaction;
public class accounts {
    public String accountNumber;
    public int balance;
    public accounts(String accountNumber,int balance) {
        this.accountNumber=accountNumber;
        this.balance=balance;
    }
    public void deposit(int amnt){
        balance+=amnt;
        System.out.println("Deposited "+amnt+" to "+accountNumber);
    }
    public void withdraw(int amnt){
        if(balance<amnt){
            System.out.println("Insufficient amount");
        }
        else{
            balance-=amnt;
            System.out.println("Withdrawn "+amnt+" from "+accountNumber);
        }
    }
}