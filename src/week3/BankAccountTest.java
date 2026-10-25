package week3;

public class BankAccountTest {
    public static void main(String[] args) {
        BankAccount a = new BankAccount(1020);
        System.out.println(a.getBalance());      // expected: 1120.0

        System.out.println(a.withdraw(500));    // too much: prints "Not enough balance", then 1120.0
        System.out.println(a.deposit(600));      // invalid: prints "Invalid amount", then 1120.0
    }
}
