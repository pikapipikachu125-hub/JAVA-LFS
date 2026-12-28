package day14;
class movie{
    String movie;
    int price;
    int members;
    double total;

    public movie(String movie, int price, int members) {
        this.movie = movie;
        this.price= price;
        this.members = members;
       

    }
    void display(){
        System.out.println("Movie: "+movie);
        if (members<4 && members!=0){
            total= (price*members);
        }else if (members>=4 && members<7){
            total= ((price*members)-(price*members)*0.1);
        }else {
            total= ((price*members)-(price*members)*0.2);
        }
        System.out.println("Total Amount: "+total);
    }
    
    
}
public class movieticketbook {
    public static void main(String[] args) {
        movie m = new movie("Leo", 200, 5);
        m.display();
    }
}
