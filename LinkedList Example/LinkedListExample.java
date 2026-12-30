import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {

        // Creating LinkedList
        LinkedList<String> names = new LinkedList<>();
        names.add("Saiful");
        names.add("Rahim");
        names.add("Karim");

        names.addFirst("Robin");

        names.set(1, "Sakib");

        names.removeLast();

        names.add("Rakib");

        System.out.println("\n=====The names are: =====");
        System.out.println(names);
    }
}
