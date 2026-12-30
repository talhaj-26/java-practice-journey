public class Car {

    String color;
    String brand;
    Float price;
    String model;
    Boolean isElectric;
    Boolean isAutomatis;
    Boolean isManual;

    public Car() {
    }

    public Car(
            String brand,
            String color) {
        this.brand = brand;
        this.color = color;
    }

    public Car(
            String brand,
            String color,
            String model,
            Float price) {
        this.brand = brand;
        this.color = color;
        this.model = model;
        this.price = price;
    }

    public Car(
            String brand,
            String color,
            Boolean isAutomatis,
            Boolean isElectric,
            String model,
            Float price) {
        this.brand = brand;
        this.color = color;
        this.isAutomatis = isAutomatis;
        this.isElectric = isElectric;
        this.model = model;
        this.price = price;
    }
}
