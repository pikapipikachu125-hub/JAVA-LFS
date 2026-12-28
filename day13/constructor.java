package day13;


public class constructor {
    public static void main(String[] args) {
        student s= new student();
        s.display();
}
}
class student{
    int a;
    int b;
    String name;

    student() {
        a=10;
        b=20;
        name ="Saran";
    }
    void display(){
        System.out.println(name+" "+a+" "+b);
    }
}
