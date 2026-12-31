package day18;

class bank{
    int balance =10000;
    synchronized void withdraw (int amt){
        if (amt<balance){
            System.out.println(Thread.currentThread().getName());
            balance-=amt;
            System.out.println(balance);
        }else{
            System.out.println(Thread.currentThread().getName());
            System.out.println("Insufficient bal");
        }
    }
}

public class synchronization {
    public static void main(String[] args) {
        bank b = new bank();
        Thread t1 = new Thread(()-> b.withdraw(7000));
        Thread t2 = new Thread(()-> b.withdraw(7000));
        t1.start();
        t2.start();
    }
}
