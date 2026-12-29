package inheritancemultilevel;

// Create Device → Computer → Laptop. Add different specifications at each level.
class device{
    String Devname;

    public device(String Devname) {
    this.Devname = Devname;
    }
    void display(){
        System.out.println("Device Name : "+Devname);
    }
}
class Computer extends  device{
    String Model;

    public Computer(String Model) {
        super("NM45G");
        this.Model = Model;
    }
    void display2(){
        super.display();
        System.err.println("Model : "+Model);
    }
}
class Laptop extends Computer{
    int num ;

    public Laptop(int num) {
        super("GHJ87");
        this.num = num;
    }

    void display3(){
        super.display2();
        System.out.println("Laptop : "+num);
    }
}
public class prblm3 {
    public static void main(String[] args) {
        Laptop l = new Laptop(258852);
        l.display3();
    }
}
