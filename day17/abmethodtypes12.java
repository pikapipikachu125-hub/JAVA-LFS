
package day17;

interface a {

    void abc(); 
    void dfc();

    default void ghi() {
        System.out.println("Default");
    }

    static void jkl() {
        System.out.println("Default Static Method");
    }
}

class b implements a {

    public void abc() {
        System.out.println("ABC");
    }

    public void dfc() {
        System.out.println("DFC");
    }

    private static void jkl() {
        System.out.println("JKL");
    }
}

public class abmethodtypes12 {

    public static void main(String[] args) {

        b abc = new b();

        abc.abc();
        abc.dfc();

        abc.ghi();

        a.jkl();

    }
}
