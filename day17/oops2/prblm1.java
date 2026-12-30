package day17.oops2;
class AreaCalculator{
    int area(int side){
        return side*side;
    }
    int area(int length, int breath){
        return (length*breath);
}
double area(double radius){
    return (3.14*radius*radius);
}
}

public class prblm1 {
    public static void main(String[] args) {
        AreaCalculator a= new AreaCalculator();
        System.out.println(a.area(4));
        System.out.println(a.area(4, 3));
        System.out.println(a.area(4.0));

    }
}
