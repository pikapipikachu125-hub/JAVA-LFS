package day14;

class plan101{
    int planid ;
    int validity;
    int data;
    int price;

    public plan101(int planid, int validity, int data, int price ) {
        this.planid =planid;
        this.validity =validity;
        this.data=data;
        this.price=price;
    }
    void display(){
        System.out.println("Plan Id:"+planid);
        System.out.println("Validity: "+validity+" days");
        System.out.println("Total data: "+data+" GB");
        System.out.println("Price: "+price);
    }
        
}

public class mobilerechargeplan {
    public static void main(String[] args) {
        plan101 c1= new plan101(101,28 , 2*28, 299);
        c1.display();
    }
}
