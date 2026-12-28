package day15;

class parent{
    void parent(){
        System.out.println("parent");
    }
}

class child extends parent{
    void child(){
        super.parent();
        System.out.println("Child");
    }
}

public class singleinheritance {
    public static void main(String[] args) {
        child p = new child();
        p.child();
    }
}
