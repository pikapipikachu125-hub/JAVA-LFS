package day17.oops2;

//Create a Shape class with an area method. Override it in Circle and Rectangle.
class Shape{
    void area(){
        System.out.println("Calculating area");
    }
}
class circle extends Shape{
    @Override
    void area(){
        System.out.println("Circle");
    }
}
class Rectangle extends Shape{
    @Override
    void area(){
        System.out.println("Rectanangle");
    }
}
public class shape {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.area();
        circle c = new circle();
        c.area();
        Shape s = new Shape();
        s.area();
    }
}
