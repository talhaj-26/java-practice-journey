public class StringClass4 {
    public static void main(String[] args) {
        String name = "Talha Jubayer";
        // 1. Length().
        System.out.println("\n=====1. Length()=====");
        System.out.println(name.length());

        // 2. charAt().
        System.out.println("\n=====2. charAt()=====");
        System.out.println(name.charAt(3));

        // 3. indexOf().
        System.out.println("\n=====3. indexOf()=====");
        System.out.println(name.indexOf("J"));

        // 4. toUpperCase().
        System.out.println("\n=====4. toUpperCase()=====");
        System.out.println(name.toUpperCase());

        // 5. toLowerCase().
        System.out.println("\n=====5. toLowerCase()=====");
        System.out.println(name.toLowerCase());

        // 6. contains().
        System.out.println("\n=====6. contains())=====");
        System.out.println(name.contains("Talha"));

        // 7. startsWith().
        System.out.println("\n=====7. startsWith()=====");
        System.out.println(name.startsWith("Tal"));

        // 8. endsWith().
        System.out.println("\n=====8. endsWith()=====");
        System.out.println(name.endsWith("yer"));

        // 9. lastIndexof().
        System.out.println("\n=====9. lastIndexof()=====");
        System.out.println(name.lastIndexOf("J"));

        // 10. substring().
        System.out.println("\n=====10. substring()=====");
        System.out.println(name.substring(6).toUpperCase());
        System.out.println(name.substring(0, 5));

        // 11. replace().
        System.out.println("\n=====11. replace()=====");
        System.out.println(name.replace("Talha Jubayer", "Rifle Monster"));

        // 12. trim().
        System.out.println("\n=====12. trim()=====");
        System.out.println(name.trim());

        // 13. isEmpty().
        System.out.println("\n=====13. isEmpty()=====");
        System.out.println(name.isEmpty());

        // 14. isBlank().
        System.out.println("\n=====14. isBlank()=====");
        System.out.println(name.isBlank());

        // 15. compareTo().
        System.out.println("\n=====15. compareTo()=====");
        System.out.println("A".compareTo("Z"));

        // 16. equalsIgnoreCase().
        System.out.println("\n=====16. equalsIgnoreCase()=====");
        System.out.println(name.equalsIgnoreCase("talha jubayer"));

        // 17. split().
        System.out.println("\n=====17. split()=====");
        String name1 = "Java,Spring,Angular,Oracle,Mysql";
        String[] names = name1.split(",");
        for (String name2 : names) {
            System.out.println(name2);
        }

        // 18. join().
        System.out.println("\n=====18. join()=====");
        String[] names1 = {"Java", "Spring", "Angular", "Oracle", "Mysql"};
        String result = String.join("-", names1);
        System.out.println(result);

        // 19. repeat().
        System.out.println("\n=====19. repeat()=====");
        System.out.println("Java, ".repeat(5));

        // 20. equals().
        System.out.println("\n=====20. equals()=====");
        System.out.println(name.equals("Talha Jubayer"));
    }
}
