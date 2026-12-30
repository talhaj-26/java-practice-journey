import java.util.HashSet;
import java.util.Set;

public class UniqRandomNumClass7 {
    public static void main(String[] args) {

        // Find out the ten unique Random numbers.
        random();
    }

    public static void random() {
        Set<Integer> uniquenum = new HashSet<>();
        while (uniquenum.size() < 10) {
            int number =(int) (Math.random() * 100) + 1;
            uniquenum.add(number);
        }
        System.out.println("\n10 Unique Random Numbers: ");
        System.out.println(uniquenum);
    }
}
