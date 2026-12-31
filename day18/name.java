package day18;
class nick extends Thread{
    String name;

    public nick(String name) {
    this.name = name;
    }
public void run(){
    for (int i=0;i<5;i++){
    System.out.println(name);

    }
}
    
}
public class name {
    public static void main(String[] args) {
        nick n = new nick("Saran");
        n.start();
    }
    
}
