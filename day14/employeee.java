package day14;
class salary{
    int employee;
    String name;
    int salary;
    int exp;
    double bonus;
    double tax;

    public salary(int employee, String name,int salary, int exp) {
        this.name = name;
        this.employee = employee;
        this.salary= salary;
        this.exp =exp;
    
    }
        void display(){

            System.out.println("HRA: "+(salary*0.2));
            System.out.println("DA: "+(salary*0.1));
            if (exp<2){
                bonus = 0;
            }else if (exp>=2 && exp<=5){
                bonus = (salary*0.05);
            }else {
                bonus=(salary*0.1);
            }
            System.out.println("Bonus: "+bonus);
            System.out.println("Gross Salary: "+((salary*0.2)+(salary*0.1)+bonus+salary));
            double d= ((salary*0.2)+(salary*0.1)+bonus+salary);
            if (d<50000)
                tax = 0;
            else 
                tax = (d*0.05);
            System.out.println("Tax: "+ tax);
            System.out.println("Net Salary: "+(d-tax));
        }

    
}
public class employeee {
    public static void main(String[] args) {
        salary s1 = new salary(101, "Saran", 40000, 6);
        s1.display();
    }
}
