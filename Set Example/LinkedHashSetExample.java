import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetExample {

    public static void linkedHashSetExample() {

        System.err.println("\n======== LinkedHashSet Example =========");
        Set<String> car = new LinkedHashSet<>();

        car.add("Audi");
        car.add("BMW");
        car.add("Honda");
        car.add("Toyota");
        car.add("Mercedes");
        car.add("Lamborghini");
        car.add("Bentley");
        car.add("Maserati");
        car.add("Acura");
        car.add("Lexus");
        car.add("Jeep");
        car.add("Subaru");
        car.add("Volvo");
        car.add("Kia");
        car.add("Mitsubishi");
        car.add(null);
        car.add("Rolls Royce");
        car.add("Ferrari");
        car.add("Bugatti");
        car.add("Tesla");
        car.add("Chevrolet");
        car.add("Ford");
        car.add("Hyundai");
        car.add("Kia"); // Duplicate
        car.add("Nissan");
        car.add("Mazda");
        car.add("Subaru");
        car.add("Volkswagen");
        car.add("Jaguar");
        car.add("Land Rover");
        car.add("Porsche");
        car.add("Aston Martin");
        car.add("Lexus"); // Duplicate
        car.add(null);
        car.add("Infiniti");

        System.err.println(car);
    }
}
