package day14;

class person{
    String name;

    public person(String name) {
    this.name = name;
    }
}
class student0 extends person{
    int Rollno;

    public student0(String name, int Rollno) {
        super("SAran");
        this.Rollno = Rollno;
    }
    void display(){
        System.out.println(name);
    }
}

public class super11 {
    public static void main(String[] args) {
        student0 s1= new student0("Saraaan", 96);
        s1.display();
    }
}
