package day14;
class trade{
    String Model;
    int rate;
    int years;
    String status;
    double value;
    
    

    public trade(String Model, int rate, int years, String status) {
        this.Model=Model;
        this.rate=rate;
        this.years=years;
        this.status=status;
    
    }
    void display(){
        if (years ==1){
            value=(rate*0.8);
        }else if (years == 2){
            value = (rate*0.6);
        }else if(years==3){
            value = (rate*0.4);
        }else{
            value = (rate*0.2);
        }
    

    if (status.equals("damaged")){
        double total = (value)-(value*0.250);
        System.out.println("Resale Value: "+total);
    }else 
        System.out.println("Resale Value: "+value);

}
}
public class mobilephonetrad
{
    public static void main(String[] args) {
        trade t = new trade("Samsung", 20000,2,"damaged");
        t.display();
    }
}
