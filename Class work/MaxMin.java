
public class MaxMin {
    public static void main(String[] args) {
        System.out.println("\n====Max-Min number among n number of values====");
        
        // 11. Max-Min number among n number of values.
        int[] num = {25, 80, 15, 100, 45, 70};
        int Max = num[0];
        int Min = num[0];
        for (int nummax : num){
            if (nummax > Max){
                Max = nummax;
            }
            if (nummax < Min){
                Min = nummax;
            }
        }
        System.out.println("\nThe largest number is: " + Max);
        System.out.println("\nThe smallest number is: " + Min);
    }
}
