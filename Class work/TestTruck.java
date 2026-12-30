public class TestTruck {

    public static void main(String[] args) {

        Truck t = new Truck();

        t.speed = 100;
        t.regularPrice = 50000;
        t.color = "Blue";
        t.weight = 1500;

        System.out.println("\nSale Price = " + t.getSalePrice());
    }
}
