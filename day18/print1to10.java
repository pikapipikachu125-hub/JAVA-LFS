package day18;
class numbers extends Thread{
        public  void run(){
            for(int i=1; i<=10;i++){
                System.out.println(i);
            }
        }
}

public class print1to10 {
    public static void main(String[] args) {
        numbers n = new numbers();
        n.start();
    }
}
