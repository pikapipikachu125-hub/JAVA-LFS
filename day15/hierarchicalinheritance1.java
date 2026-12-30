package day15;

class company {
    void display(){
        System.out.println("HR");
    }
}
class Emp1 extends company{
    void display(){
        super.display();
        System.out.println("EMP 1");
    }
}
class Emp2 extends company{
    void display(){
        
        System.out.println("EMP 2");
    }
}
class Emp3 extends company{
    void display(){
       
        System.out.println("EMP 3");
    }
}

public class hierarchicalinheritance1 {
    public static void main(String[] args) {
        Emp1 e = new Emp1();
        e.display();
        Emp2 f = new Emp2();
        f.display();
        Emp3 g = new Emp3();
        g.display();
    }
}
