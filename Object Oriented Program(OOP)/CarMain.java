public class CarMain {
    public static void main(String[] args) {
        System.out.print("\n");

        Car BMW = new Car();
        // Set BMW details.
        BMW.brand = "BMW";
        BMW.color = "Black";
        BMW.model = "M5";
        BMW.price = 1000000f;
        BMW.isElectric = false;
        BMW.isAutomatis = false;
        BMW.isManual = true;

        // BMW details print.
        System.out.println("Brand: " + BMW.brand);
        System.out.println("Color: " + BMW.color);
        System.out.println("Model: " + BMW.model);
        System.out.println("Price: " + BMW.price);
        System.out.println("isElectric: " + BMW.isElectric);
        System.out.println("isAutomatis: " + BMW.isAutomatis);
        System.out.println("isManual: " + BMW.isManual);

        System.out.println("\n");

        Car Lamborghini = new Car();
        // Set Lamborghini details.
        Lamborghini.brand = "Lamborghini";
        Lamborghini.color = "Red";
        Lamborghini.model = "Aventador";
        Lamborghini.price = 2000000f;
        Lamborghini.isElectric = false;
        Lamborghini.isAutomatis = true;
        Lamborghini.isManual = false;

        // Lamborghini details print.
        System.out.println("Brand: " + Lamborghini.brand);
        System.out.println("Color: " + Lamborghini.color);
        System.out.println("Model: " + Lamborghini.model);
        System.out.println("Price: " + Lamborghini.price);
        System.out.println("isElectric: " + Lamborghini.isElectric);
        System.out.println("isAutomatis: " + Lamborghini.isAutomatis);
        System.out.println("isManual: " + Lamborghini.isManual);

    }
}
