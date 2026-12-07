package Week11;

class info{
    String name = "Latif";
    int roll_no = 42;
}

class iden extends info{
    String f_name = "M.Tariq";
    void a(){
        System.out.println(f_name);
    }
}

class Sem_info extends iden{
    int sem_no = 2;
    String dep_name = "CE";

    void b(){
        System.out.println(sem_no+"------"+dep_name);
    }
}

public class Task4 {
    static void main(String[] args) {
        Sem_info s = new Sem_info();
        s.a();
        s.b();

    }
}
