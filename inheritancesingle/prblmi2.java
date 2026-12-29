package inheritancesingle;

class employee {
    String name ;
    int salary;

    public employee(String name) {
    this.name = name;
    }
    
    void name(){
        System.out.println("Name : "+name);
    }
    void salary(){
        System.out.println("Salary: "+salary);
    }
}
class manager extends employee{
    String dept;

    manager(String name, int salary,String dept) {
    this.dept = dept;
    super(name);
    this.salary = salary;
    }
    void display(){
        super.name();
        super.salary();
        System.out.println("Department : "+dept);
    }
}
public class prblmi2 {
    public static void main(String[] args) {
        manager m = new manager("SARAN", 45000, "Hr");
        m.display();
        
    }
}
