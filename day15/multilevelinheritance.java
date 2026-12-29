package day15;

class animal {
    void display(){
        System.out.println("Animal");
    }
}
class dog extends animal{
    void display1(){
        super.display();
        System.out.println("DOG");
    }
}
class cat extends dog{
    void display2(){
        super.display1();
        System.out.println("CAT");
    }
}

public class multilevelinheritance {
    public static void main(String[] args) {
        cat c = new cat();
        c.display2();
    }
}
