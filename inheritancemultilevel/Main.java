
package inheritancemultilevel;
class Account {
    double balance = 10000;

    void display() {
        System.out.println("Balance: " + balance);
    }
}

class BankAccount extends Account {
    void deposit(double amount) {
        balance += amount;
        System.out.println("After Deposit: " + balance);
    }

    void withdraw(double amount) {
        super.display();
        balance -= amount;
        System.out.println("After Withdrawal: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    void interest() {
        super.withdraw(1000);
        super.deposit(2000);

        double rate = 5;
        double interest = balance * rate / 100;

        System.out.println("Interest: " + interest);
    }
}

public class Main {
    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount();
        s.interest();
    }
}
