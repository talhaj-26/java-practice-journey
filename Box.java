public class Box<T> {

    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public static void main(String[] args) {

        System.out.println("\n===========Generic Class===========");

        Box<String> Box1 = new Box<>("JEE/TCLK-A/71/01/2026");
        System.out.println(Box1.getValue());

        Box<Integer> Box2 = new Box<>(2026);
        System.out.println(Box2.getValue());

        Box<Double> Box3 = new Box<>(2026.00);
        System.out.println(Box3.getValue());

        Box<Character> Box4 = new Box<>('A');
        System.out.println(Box4.getValue());

        Box<Boolean> Box5 = new Box<>(true);
        System.out.println(Box5.getValue());

        Box<Float> Box6 = new Box<>(2026.00f);
        System.out.println(Box6.getValue());

        Box<Long> Box7 = new Box<>(2026L);
        System.out.println(Box7.getValue());
    }
}
