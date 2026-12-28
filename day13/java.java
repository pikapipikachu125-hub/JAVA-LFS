package day13;

public class java {
    void calculate (){
        if (unit<=100){
            total = total + unit*2;
        }else if (unit >100){
            total = total+(100*2)+(unit-100)*3;
        }else if(unit>200){
            total=total+(100*2)+(100*3)+(unit-200)*5;
        }else(unit>=400){
            total = total+(100*2)+(100*3)+(200*5)+(unit-400)*7;
        }
    }
}
