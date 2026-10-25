package week3;

public class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public double getBalance(){
        return this.balance;
    }

    public double deposit(double amount){
        if (amount > 0) {
            this.balance += amount;
        }
        else {
            System.out.println("Invalid amount");
        }
        return this.balance;
    }

    public double withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (amount > this.balance) {
            System.out.println("Not enough balance");
        } else {
            this.balance -= amount;
        }
        return this.balance;
    }
}
