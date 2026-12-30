public class Object_Products {
    public static void main(String[] args) {
        // add values.
        Object_p_Class5 p1 = new Object_p_Class5();
        p1.P_id = 1;
        p1.P_name = "Talha";
        p1.P_description = "abc";
        p1.Standard_cost = 100.0;
        p1.List_price = 200.0;
        p1.Category_id = 1;

        Object_p_Class5 p2 = new Object_p_Class5();
        p2.P_id = 2;
        p2.P_name = "Jubayer";
        p2.P_description = "xyz";
        p2.Standard_cost = 300.0;
        p2.List_price = 400.0;
        p2.Category_id = 2;

        // print values.
        p1.p_print();
        p2.p_print();
}
}
