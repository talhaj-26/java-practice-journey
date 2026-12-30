
import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args){

        // ArrayList example
        ArrayList<String> students = new ArrayList<>();

        // Add elements to the ArrayList
        students.add("John");
        students.add(null);
        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");
        students.add("");

        // Print the ArrayList
        System.out.println("\nOriginal ArrayList: " + students);

        // add (index, value)
        students.add(1, "Rahim");
        System.out.println("\nAfter add (index, value): " + students);

        // get()
        System.out.println("\nStudent at index 2 : " + students.get(2));

        // set()
        students.set(0, "Sabbir");
        System.out.println("\nAfter set(): " + students);

        // contains()
        System.out.println("\nContains Hasan: " + students.contains("Hasan"));

        // indexOf()
        System.out.println("\nIndex of Karim: " + students.indexOf("Karim"));

        // remove(object)
        students.remove("Alice");
        System.out.println("\nAfter remove(object): " + students);

        // remove(index)
        students.remove(2);
        System.out.println("\nAfter remove(index): " + students);

        // size()
        System.out.println("\nSize of ArrayList: " + students.size());

        // isEmpty()
        System.out.println("\nIs Empty: " + students.isEmpty());

        // for-each loop
        System.out.println("\nUsing Enhanced For Loop");

        for (String name : students){
            System.out.println(name);
        }

        for (int i = 0; i < students.size(); i++){
            System.out.println(students.get(i));
        }

        // clear()
        students.clear();
        System.out.println("\nAfter clear(): " + students);

    }
}
