package Week11;

class A{
    void abc(){
        System.out.println("Latif Tariq");
    }
}

class B extends A{
    void def(){
        System.out.println("Aspirine 18");
    }
}

public class Task1 {
    static void main(String[] args) {

        A a = new A();
        B b = new B();
        b.abc();
        b.def();
    }
}




