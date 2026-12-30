import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        // Create object of CartService
        CartService cs = new CartService();

        // Create Product List
        ArrayList<Cart> c = cs.createProductList();

        // Print all products
        cs.printAllProducts(c);
        // Calculate Total Bill
        cs.calculateTotalBill(c);
        // Print products costing more than 10000
        cs.printProductsCostingMoreThan10000(c);
        // Count products whose quantity is greater than 1
        cs.countProductsQuantityGreaterThan1(c);
        // Find the most expensive product
        cs.findMostExpensiveProduct(c);
        // Find the cheapest product
        cs.findCheapestProduct(c);
        // Print products whose name starts with 'M'
        cs.printProductsStartingWithM(c);
        // Print products whose total cost is greater than 20000
        cs.printProductsCostingMoreThan20000(c);
        // Apply Discount
        cs.applyDiscount(c);
    }
}
