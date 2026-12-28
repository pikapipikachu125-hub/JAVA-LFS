package day14;

class ride{
    String name;
    int distance;
    int wait;
    String pack;
    int travel;

    public ride(String pack, int distance, int wait, String name) {
        this.name = name;
        this.distance= distance;
        this.pack=pack;
        this.wait =wait;
    }
        void display(){
                int base = 50;
                if (distance<=5){
                    travel = (distance*10)+base;
                }else if (distance>=6 distance<=10){
                    travel = (distance*15)+base;
                }else if (distance>=15)
                    travel = (distance*20)+base;

                double t=((travel+(wait*2)+base))*0.2;
                System.out.println("Base Fare: "+base);
                System.out.println("Distance Charge: "+travel);
                System.out.println("Waiting Charge: "+(wait*2));
                System.out.println("Premium Charge: "+t);
                System.out.println("Total Fare: "+t+base+travel+(wait*2));
                }
}


public class cabt {
    public static void main(String[] args) {
        ride r = new ride("Premium", 18, 10, "Arun");
        ride r2 = new ride("Not Premiun", 18, 10, "Prithivraj");
        r.display();
        r2.display();
    }
}
