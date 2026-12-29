package inheritancesingle;

class  person{
    String name;
    int age ;

    void name(){
    System.out.println("Name : "+name);
    }
    void age (){
        System.out.println("Age : "+age);
    }
}
class Student extends person{
    int rollno;
    int marks;

    public Student(String name, int age, int rollno, int marks) {
    this.name = name;
    this.age = age;
    this.rollno = rollno;
    this.marks = marks;
    }
    void display(){
        super.name();
        super.age();
        System.out.println("Roll no : "+rollno);
        System.err.println("Marks : "+marks);
    }
}
public class prblmi3 {
    public static void main(String[] args) {
        Student s= new Student("Saran", 19, 96, 100);
        s.display();
    }
}
