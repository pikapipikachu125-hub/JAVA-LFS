package day17;

@FunctionalInterface
interface  cal{
    int add(int a, int b);

}

public class Functioninterface {
    public static void main(String[] args) {
        cal c = (a,b) -> a+b;
        System.out.println(c.add(10, 20 ));
    }
}
