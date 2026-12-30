package day17.oops2;
//Create a class Printer with overloaded print methods for int, String and double.

class print{

    int add(int a){
    return a;}

    String name(String v){
        return v;
    }
    double sub(double ab ){
return ab;
    }
}

public class printer {
    public static void main(String[] args) {
        print p = new print();
       System.out.println(p.add(10));
        System.out.println(p.name("Saran"));
        System.out.println(p.sub(10.25));
    }
}
