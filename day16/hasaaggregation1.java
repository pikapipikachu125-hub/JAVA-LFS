package day16;
class Professor{
    String name; //  it perform ahh weak method 

    public Professor(String name) {
        this.name = name;
    }

    }

class department {
    String name;
    Professor pro;

    public department(String name,Professor pro) {
     this.name = name;
     this.pro = pro;
    }
    void display(){
        System.out.println("DEPT : "+name);
        System.out.println("Professor :"+pro.name);
    }
    
}
public class hasaaggregation1 {
    public static void main(String[] args) {
    Professor p = new Professor("Saran");
    department d = new department("ECE",p);
    d.display();
    }
    
}
