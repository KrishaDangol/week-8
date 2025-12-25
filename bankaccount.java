
/**
 * Write a description of class bankaccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class bankaccount
{
    private int accountNumber;
    private double balance;
    private String name;
    
    public bankaccount(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }
   
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}
