package day14;

public class construtorcalling1 {
    public static void main(String[] args) {
        sample s1 = new sample("saran", 19);
        s1.display();
    }
}


class sample{
    String name;
    int age;

    sample(String name) {
        this.name = name;
    }
    sample(String name, int age){
    this(name);
    this.age=age;
    }

    void display(){
        System.out.println(name+" "+age);
    }
}
