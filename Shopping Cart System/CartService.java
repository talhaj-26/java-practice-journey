import java.util.ArrayList;

public class CartService {

    public ArrayList<Cart> createProductList() {

        ArrayList<Cart> c = new ArrayList<>();

        c.add(new Cart(1, "Laptop", 70000, 1));
        c.add(new Cart(2, "Mouse", 800, 2));
        c.add(new Cart(3, "Keyboard", 1500, 1));
        c.add(new Cart(4, "Monitor", 18000, 2));
        c.add(new Cart(5, "Pen Drive", 900, 3));

        return c;
    }

    // 1. Print all products
    public void printAllProducts(ArrayList<Cart> c) {
        System.out.println("\n======= All Products =======");

        // // Using for loop
        // for (int i = 0; i < c.size(); i++) {
        // System.out.println(c.get(i));
        // }

        // Using for each
        for (Cart cart : c) {
            System.out.println(cart);
        }
    }

    // 2. Calculate Total Bill
    public void calculateTotalBill(ArrayList<Cart> c) {
        double totalBill = 0;

        // // Using for loop
        // for (int i = 0; i < c.size(); i++) {
        // totalBill += c.get(i).getTotalCost();
        // }
        // System.out.println("\nTotal Bill: " + totalBill);

        // Using for each
        for (Cart cart : c) {
            totalBill += cart.getTotalCost();
        }
        System.out.println("\nTotal Bill: " + totalBill);
    }

    // 3. Print products costing more than 10000.
    public void printProductsCostingMoreThan10000(ArrayList<Cart> c) {
        System.out.println("\n======= Products costing more than 10000: =======");

        for (Cart cart : c) {
            if (cart.getTotalCost() > 10000) {
                System.out.println(cart);
            }
        }
    }

    // 4. Count products whose quantity is greater than 1.
    public void countProductsQuantityGreaterThan1(ArrayList<Cart> c) {
        int count = 0;

        for (Cart cart : c) {
            if (cart.getQuantity() > 1) {
                count++;
            }
        }
        System.out.println("\n Count: " + count);
    }

    // 5. Find the most expensive product.
    public void findMostExpensiveProduct(ArrayList<Cart> c) {
        double maxCost = c.get(0).getTotalCost();

        for (Cart cart : c) {
            if (cart.getTotalCost() > maxCost) {
                maxCost = cart.getTotalCost();
            }
        }
        System.out.println("\n========== Most Expensive Product: =========");
        System.out.println(maxCost);
    }

    // 6. Find the cheapest product
    public void findCheapestProduct(ArrayList<Cart> c) {
        double minCost = c.get(0).getTotalCost();

        for (Cart cart : c) {
            if (cart.getTotalCost() < minCost) {
                minCost = cart.getTotalCost();
            }
        }
        System.out.println("\n========== Cheapest Product: =========");
        System.out.println(minCost);
    }

    // 7. Print products whose name starts with 'M'.
    public void printProductsStartingWithM(ArrayList<Cart> c) {
        System.out.println("\n========== Products starting with 'M': =========");
        for (Cart cart : c) {
            if (cart.getProductName().startsWith("M")) {
                System.out.println(cart);
            }
        }
    }

    // 8. Print products whose total cost is greater than 20000.
    public void printProductsCostingMoreThan20000(ArrayList<Cart> c) {
        System.out.println("\n========== Products costing more than 20000: =========");
        for (Cart cart : c) {
            if (cart.getTotalCost() > 20000) {
                System.out.println(cart);
            }
        }
    }

    // 9. Apply Discount
    public void applyDiscount(ArrayList<Cart> c) {

        System.out.println("\n===== Discounted Products (10%) =====");

        for (Cart cart : c) {

            double discountPrice = cart.getPrice() - (cart.getPrice() * 0.10);

            System.out.println(
                    cart.getProductName()
                            + " -> Original Price : "
                            + cart.getPrice()
                            + " | Discount Price : "
                            + discountPrice);
        }
    }
}
