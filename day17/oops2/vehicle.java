class Vechicl {
    void start(){
        System.out.println("Select the type of vechicle");
    }
}
class Car extends Vechicl{
    @Override
    void start(){
        System.out.println("The Car");
    }
}
class Bike extends Vechicl{
    @Override
    void start(){
        System.out.println("The bike");
    }
}
class Bus extends Vechicl{
    @Override
    void start(){
        System.out.println("The Bus");
    }
}
public class vehicle {
    public static void main(String[] args) {
        Bus b = new Bus();
        b.start();
        Bike k = new Bike();
        k.start();
        Car c = new Car();
        c.start();
    }
}
