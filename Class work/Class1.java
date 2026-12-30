public class Class1 {
    public  static  int id = 500;
    public static  String name;

    public static void print(){
        System.out.println("-----------print-----------");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }

    public static String display(int id, String name) {
        System.out.println("---------display--------");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        return "system on " + name;
    }

    public static Integer Calculate(int x, int y){
        System.out.println("---------Calculate---------");
        return x+y;
    }

    public static void main(){
        // print();
        // int sum = Calculate();
        // System.out.println(80 + sum + 70 );
        // String result = display(1002, "Talha Jubayer");
        // System.out.println(result);
        // int result = Calculate (500, 100);
        // System.out.println (result);
        // result = Calculate (100, 100);
        // System.out.println (result);
        // result = Calculate (200, 300);
        // System.out.println (result);

    }
}
