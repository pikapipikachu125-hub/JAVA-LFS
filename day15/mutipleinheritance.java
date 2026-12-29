package day15;
interface a{
    void z();
}
interface  b{
    void y();

}
class  abc implements  a, b{
    public void z (){
        System.out.println("Abc");
    }
    public void y(){
        System.out.println("gfh");
    }

    void w(){
        System.out.println("last");
    }
}
public class mutipleinheritance {
    public static void main(String[] args) {
        abc e = new abc();
        e.z();
        e.y();
        e.w();
    }
}
