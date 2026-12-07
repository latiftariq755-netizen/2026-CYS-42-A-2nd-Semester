package Week11;
class D{
    String name;
    void name(){
        System.out.println("Latif Tariq");
    }
}

class E extends D{
    String f_name;
    void roll_no(){
        System.out.println("42");
    }
}

class F extends E{
    void f_name(){
        System.out.println("M.Tariq");
    }
}

public class Task2 {
    static void main(String[] args) {
        E b = new E();
        b.name();

        F c = new F();
        c.f_name();
    }
}
