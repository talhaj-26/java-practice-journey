public class GenericMain {

    public static void main(String[] args) {

        Generic<Integer> id = new Generic<>();
        id.setValue(1295661);

        Generic<String> name = new Generic<>();
        name.setValue("Talha Jubayer");

        Generic<Integer> age = new Generic<>();
        age.setValue(26);

        System.out.println("\nID   : " + id.getValue());
        System.out.println("Name : " + name.getValue());
        System.out.println("Age  : " + age.getValue());
    }
}
