public class Object_p_Class5 {
    // Product Database.
    // Products Table.
    public byte rating;
    public short warranty_Months;
    public int P_id;
    public String P_name;
    public String P_description;
    public Double Standard_cost;
    public Double List_price;
    public long Category_id;

    // p_print();
    public void p_print() {
        System.out.println("\n-----------p_print-----------");
        System.out.println("ID: " + P_id);
        System.out.println("Name: " + P_name);
        System.out.println("Description: " + P_description);
        System.out.println("Standard Cost: " + Standard_cost);
        System.out.println("List Price: " + List_price);
        System.out.println("Category ID: " + Category_id);
    }

    // toString();
    @Override
    public String toString() {
        return "OOPClass5 [id=" + P_id + ", P_name=" + P_name + ", P_description=" + P_description + ", Standard_cost="
                + Standard_cost + ", List_price=" + List_price + ", Category_id=" + Category_id + "]";
    }
}
