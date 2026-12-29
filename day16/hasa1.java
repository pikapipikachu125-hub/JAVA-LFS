package day16;

class teacher{
    String name;

    teacher(String name){
        this.name= name; // association

    }
    void teach(student s){
        System.out.println(name+ " teaches "+ s.name);
    }
}

class student{
    String name;

    student(String name){
        this.name = name;

    }
}

public class hasa1 {
    public static void main(String[] args) {
        teacher t = new teacher("Saran");
        student s = new  student("Abc");
        t.teach(s);
    }
}
