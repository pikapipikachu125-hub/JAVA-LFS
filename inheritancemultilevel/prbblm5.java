package inheritancemultilevel;

class animal{
    String name;
    void
}
class  Dog extends animal{
    @Override
    void sound (String name){
        System.out.println("Dog "+ name);
    }
}

public class prbblm5 {
    public static void main(String[] args) {
        Dog d= new Dog();
        d.sound("Hlo");
    }
}
