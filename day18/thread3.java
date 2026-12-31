package day18;
class a extends Thread{
    @SuppressWarnings("override")
    public void run(){
        System.out.println("First");
    }
}
class b extends Thread{
    @SuppressWarnings("override")
    public void run (){
        System.out.println("Second");
    }
}
class c extends Thread{
    @SuppressWarnings("override")
    public void run(){
        System.out.println("Third");
    }
}
public class thread3 {
    public static void main(String[] args) {
        a ab = new a();
        ab.start();
        b bc = new b();
        bc.start();
        c cd = new  c();
        cd.start();
    }
}
