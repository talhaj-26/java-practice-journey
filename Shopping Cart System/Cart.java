public class Cart {

    // Fields

    private final int id;
    private final String productName;
    private final double price;
    private final int quantity;

    // Constructor
    public Cart(int id, String productName, double price, int quantity) {
        this.id = id;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Getter Methods
    public int getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    // Business Methods
    public double getTotalCost() {
        return price * quantity;
    }

    // Display Method
    @Override
    public String toString() {
        return "[" +
                "ID: " + id + ", " +
                "Product Name: " + productName + ", " +
                "Price: " + price + ", " +
                "Quantity: " + quantity + ", " +
                "Total Cost: " + getTotalCost() +
                "]";
    }
}
