package day19;

interface Addition {
    void add();
}

interface AddNumbers {
    int addd(int a, int b);
}
interface  Square {
    int squ(int a );
}
interface  oddoreven{
    void oddeven(int a);
}
interface  largest {
    void large(int a ,int b);
}
interface upper{
    void  upperc (String name);
}
interface number{
    void pos(int a);
}
interface principle{
    int sim(int p , int r, int t);
}
interface factorial{
    void fact(int f);
}

public class lambaexp {

    public static void main(String[] args) {

        Addition obj = () -> {
            System.out.println("Hello");
        };

        AddNumbers obj1 = (a, b) -> {
            return a + b;
        };
        Square obj2 =(a) -> {
            return a*a;
        };
        oddoreven obj3 =(a) -> {
            if (a%2==0){
                System.out.println("Even");
            }else{ 
                System.out.println("Odd");
            }
            };
        largest obj4 = (a,b) -> {
                if(a>b){
                    System.out.println(a);
                }else {
                    System.out.println(b);
                }
        };
        upper obj5 =(name) -> {
            System.out.println(name.toUpperCase());
        };
        number obj6 =(a) -> {
            if (a%2==0){
                System.out.println("Positive");
            }else{ 
                System.out.println("Negative");
            }
            };
        principle obj7 = (p,r,t) -> {
            return (p*r*t) / 100;
        };
        factorial obj8 = (a) -> {
            int fact =1;
            for (int i=1;i<=a;i++){
                fact = fact*i;
            }System.out.println(fact);
        };

        obj.add();
        System.out.println(obj1.addd(20, 30));
        System.out.println(obj1.addd(20, 50));
        System.out.println(obj2.squ(5));
        obj3.oddeven(56);
        obj4.large(50, 25);
        obj5.upperc("java");
        obj6.pos(46);
        System.out.println(obj7.sim(10000, 50, 12));
        obj8.fact(5);



    }   
}