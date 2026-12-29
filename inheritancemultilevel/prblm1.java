package inheritancemultilevel;

//Create three classes: Animal, Mammal, and Dog. Each class should have one unique method.

class Animal{
    void animal1(){
        System.out.println("Wild");
    }
}
class Mammal extends Animal{
    void animal2(){
        super.animal1();
        System.out.println("Wild 2");
    }
}
class Dog extends Mammal{
    void animal3(){
        super.animal2();
        System.out.println("Wild 3");
    }
}

public  class prblm1{
    public static void main(String[] args) {
        Dog d= new Dog();
        d.animal3();
    }
}