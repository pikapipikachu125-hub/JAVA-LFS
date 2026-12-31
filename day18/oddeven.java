package day18;
class odd extends  Thread{
    @SuppressWarnings("override")
    public void run(){
        for (int i = 1; i < 10; i++) {
            if (i%2==0){
                System.out.println("Even  : "+i);
            }
        }
    }
}
class even extends Thread{
    @SuppressWarnings("override")
    public void run(){
        for (int i =0 ;i<=10;i++){
            if (i%2!=0){
                System.out.println("Odd : "+i);
            }
        }
    }
}

public class oddeven {
    public static void main(String[] args) {
        odd o = new odd();
        even e = new even();
        o.start();
        e.start();
    }
}
