package day17;

abstract class a{
    a(){
        System.out.println("Abstract constructor");
    }

    abstract  void abc();
    void def(){
        System.out.println("DEF method");
    }
}

class b extends  a{
    b(){
        System.out.println("Child Class");
    }

    @Override
    void abc(){
        System.out.println("Abc Method");
    }
}
public class abstract1 {
    public static void main(String[]args){
        b o = new b();
        o.abc();
        o.def();
        
    }
}
