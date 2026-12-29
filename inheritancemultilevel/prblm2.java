package inheritancemultilevel;

// Create Person → Employee → Developer. Store personal details, employee ID, and programming language.
class Person{
    String name;
    String Job;

    public Person(String name , String Job) {
        this.name = name;
        this.Job = Job;
    }
    void display1(){
        System.out.println("Personal Details : "+name);
        System.out.println("Work :"+Job);
    }
}

class Employee extends Person{
    int empid;

    public Employee(int empid) {
        super("Saran", "Gaming");
        this.empid = empid;
    }
    void display2(){
        super.display1();
        System.out.println("Employee ID : "+empid);
    }
}
class Developer extends Employee{
    String Lan;

    Developer(String Lan) {
        super(1010101);
        this.Lan =Lan;
    }
    void display3(){
        super.display2();
        System.out.println("Programing language :"+Lan);
    }
    
}
public class prblm2 {
    public static void main(String[] args) {
        Developer d = new Developer("JAVA PROGRAMMING");
        d.display3();
    }
}
