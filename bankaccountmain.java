
/**
 * Write a description of class bankaccountmain here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class bankaccountmain
{
    public static void main(String[] args) {

        bankaccount account = new bankaccount(123456, "kristina", 1000.0);
        
        account.deposit(500);
        System.out.println("Balance after deposit: " + account.getBalance());
        
        boolean success = account.withdraw(300);
        if (success) {
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Withdrawal failed.");
        }
    
        System.out.println("Final balance: " + account.getBalance());
    }
}
