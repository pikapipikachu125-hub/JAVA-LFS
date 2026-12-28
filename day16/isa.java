package day16;


class emp {
    void wrk(){
        System.out.println("Emp");
    }
}
class dev extends emp{
void  coding(){
    System.out.println("Dev");
}
}
public class isa {
    public static void main(String[] args) {
        dev d= new dev();
        d.wrk();
        d.coding();
    }
}
