package day17.oops2;

class  calu{

    int add(int a, int b){
        return a+b;
    }

    int add(int a , int b ,int c){
        return a+b+c;
    }

    double add(double a , double b){
    return a+b;}
}

public class add {
    public static void main(String[] args) {
        calu c = new calu();
        System.out.println("Two Intergers : "+c.add(10 , 20));
        System.out.println("THree Intergers : "+c.add(10, 20, 30));
        System.out.println("Double Ingerters : "+c.add(20.5, 25.6));
    }
}
