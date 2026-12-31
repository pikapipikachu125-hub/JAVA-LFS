package day18;

class mythread extends Thread{
    @SuppressWarnings("override")
    public void run(){
        for (int i=0;i<5;i++){
            System.out.println(i);
        }
    }
}
class mythread2 extends Thread{
    @SuppressWarnings("override")
    public void run(){
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
    }
}

public class threadfile {
    public static void main(String[] args) {
        mythread m = new mythread();
        mythread2 s = new mythread2();
        m.start();
        s.start();
    }
}
