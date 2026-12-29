package day16;

class Room{         // it perform ahh strict rule it is strong method
    void display(){
        System.out.println("Room is Available");
    }
}
class House{
    private Room room;
    House(){
        room = new Room();
    }
    void displayhouse(){
        
        System.out.println("House details");
        room.display();
        
    }
}
public class hasacomposition3 {
    public static void main(String[] args) {
        House h = new House();
        h.displayhouse();

    }
}
