package inheritancesingle;

class Vehicle {
    void start(){
        System.out.println("Start method");

    }
    void stop(){
        System.out.println("Stop medhod");
    }
}

class car extends Vehicle{
    void  drive(){
        super.start();
        super.stop();
        System.out.println("Drive Vehicle");
    }
}
public class prblm1 {
    public static void main(String[] args) {
      car c = new car();
      c.drive();
    }
}
