package day14;

class sample{
    int a;
    String b;

    sample() {
        this(10,"Saran");
    }

    public sample(int a, String b) {
        this.a=a;
        this.b=b;
    }
    void display(){
        System.out.println(b+" "+a);
    }
}

public class this1 {
    public static void main(String[] args) {
        sample s1 = new sample();
        sample s2 = new sample(10, "Raj");
        s1.display();
        s2.display();
    }
    
}
