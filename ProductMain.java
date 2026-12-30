
import java.util.ArrayList;

public class ProductMain {

    public static void main(String[] args) {

        // ArrayList<Double> num = new ArrayList<>();
        // num.add(10.5);
        // num.add(20.5);
        // num.add(30.5);
        // num.add(40.5);
        // num.add(50.5);

        // for (Double num1 : num) {
        //     System.out.println(num1);
        // }

        ArrayList<Product> pro = new ArrayList<>();

        Product p1 = new Product(1, "Laptop", 50000.0);
        Product p2 = new Product(2, "Mobile", 20000.0);
        Product p3 = new Product(3, "Tablet", 30000.0);
        Product p4 = new Product();

        pro.add(p1);
        pro.add(p2);
        pro.add(p3);
        pro.add(p4);

        pro.add(new Product(4, "Camera", 40000.0));
        pro.add(new Product(5, "Earphone", 5000.0));
        pro.add(new Product(6, "Keyboard", 2000.0));


        Product findProduct = pro.get(3);
        System.out.println("\nfindProduct: " + findProduct);
        System.out.println("\n=========== final ArrayList  ============");

        for (Product p : pro) {
            System.out.println(p);
        }
    }
}
