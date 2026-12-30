package day18;

class mythread2 extends Thread {
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(i);

            try {
                Thread.sleep(1000); // 1 second delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class threadsleep {
    public static void main(String[] args) {
        mythread2 m = new mythread2();
        m.start();
    }
}