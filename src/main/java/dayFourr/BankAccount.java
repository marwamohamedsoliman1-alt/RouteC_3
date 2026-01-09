package dayFourr;

public class BankAccount {
    // Encapsulation
    private  double initialBalance=10000;
    private  double balance=initialBalance;

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance > 0)
        this.balance += balance;
    }

}
