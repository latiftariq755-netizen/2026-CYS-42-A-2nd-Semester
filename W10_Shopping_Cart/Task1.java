package W10_Shopping_Cart;

class Customer {
    int cust_ID;
    String name;

    public Customer(int cust_ID, String name) {
        this.cust_ID = cust_ID;
        this.name = name;
    }

    void display(){
        System.out.println("The customer's ID is:"+cust_ID+"."+ " And his name is:"+name+".");
    }

    @Override
    public String toString() {
        return "Customer{" +
                "cust_ID=" + cust_ID +
                ", name='" + name + '\'' +
                '}';
    }
}

class Product {
    int prod_ID;
    String prod_name;
    float price;
    int qty;

    public Product (String prod_name, float price, int qty){
        this.prod_name = prod_name;
        this.price = price;
        this.qty = qty;
    }

    @Override
    public String toString() {
        return "Product{" +
                "prod_ID=" + prod_ID +
                ", prod_name='" + prod_name + '\'' +
                ", price=" + price +
                ", qty=" + qty +
                '}';
    }


    double total(){
         return price * qty;
    }

    void show(){
        System.out.println("The product name is:" +prod_name+ " It's price is:"+price+" And qty is:"+qty);
    }

}

public class Task1 {
    static void main(String[] args) {

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter your customerID:");
//        int cid = sc.nextInt();
//
//        System.out.println("Enter your name:");
//        String c_name = sc.next();


        Product p1 = new Product("Keyboard", 1500, 2);
        Product p2 = new Product("Mouse", 800, 1);

        Customer c1 = new Customer(1, "Asif");
        Customer c2 = new Customer(2, "Adnan");

        p1.show();
        p2.show();

        c1.display();
        c2.display();

        p1.total();


//        Scanner a  = new Scanner(System.in);
//        System.out.println("Enter product Id:");
//        int pID = a.nextInt();
//
//        System.out.println("Enter product name:");
//        String pname = a.next();
//
//        System.out.println("Enter price of product:");
//        float p_price = a.nextInt();
//
//        System.out.println("Enter product's quantity:");
//        int p_qty = a.nextInt();


    }
}
