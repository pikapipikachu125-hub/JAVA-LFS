package day17;
class a{
    private int abc;        // private variable

    public int get(){       // getter method to get private value
        return abc;
    }
    public void set(int abc){       // setter method to pass value
        this.abc=abc;
    }

    /*private  int abc(){
        return abc;
    }
    public  void def(){
        int c= abc();
        System.out.println(c);
    }*/
}
public class encapslulation {
    public static void main(String[] args) {
        a b = new a();
        b.set(10);
        System.out.println(b.get());
        
    }
}
