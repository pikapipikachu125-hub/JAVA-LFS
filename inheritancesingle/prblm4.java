package inheritancesingle;

class BankAccount{
  double balance ;

    public BankAccount(double balance) {
     this.balance = balance;
     }

  

  void deposit(double amount){

        balance = balance+ amount;
        System.out.println("Deposited Amount : "+balance);
        System.out.println("Balance : "+balance);
  }
  void withdraw (double amount){
    if (amount<=balance){
        balance-=amount;
    System.out.println("Withdraw : "+amount);
    System.err.println("Balance : "+balance);}
else {
    System.out.println("Invalid Amount");
}
}
}

class SavingsAccount extends BankAccount {
    double rate;

    SavingsAccount(double balance, double rate) {
        super(balance);
        this.rate = rate;
    }

    void calculateInterest() {
        double interest = (balance * rate) / 100;
        System.out.println("Interest: " + interest);
    }
}

public class prblm4 {
    public static void main(String[] args) {

        SavingsAccount s = new SavingsAccount(10000, 5);

        s.deposit(2000);
        s.withdraw(1000);
        s.calculateInterest();
    }
}


