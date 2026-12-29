package day15;

class HR {
    void display() {
        System.out.println("Parent");
    }
}

class emp1 extends HR {
    void display1() {
        System.out.println("Child 1");
    }
}

class emp2 extends HR {
    void display2() {
        System.out.println("Child 2");
    }
}

class emp3 extends emp1 {
    void display3() {
        System.out.println("Child 3");
    }
}

public class hybridinheritance {
    public static void main(String[] args) {
        emp3 e = new emp3();

        e.display();
        e.display1();
        e.display3();

        emp2 f = new emp2();
        f.display();
        f.display2();
    }
}