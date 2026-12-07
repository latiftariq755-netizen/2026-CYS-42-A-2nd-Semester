package Week11;

class P{
    String n = "Latif";
//    void name(){
//        System.out.println(name);
//    }
}

class H extends P{
    String name = "Tariq";
   void fname(){
       System.out.println(name);
   }
}

class C extends B{
    void f_name(){
        System.out.println("M.Tariq");
    }
}

public class Task3 {
    static void main(String[] args) {
        H b = new H();
        System.out.println(((P)b).n);

    }
}
