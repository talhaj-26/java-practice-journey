public class GenericArray<T> {
    
    private T[] array;

    public GenericArray(){}

    public GenericArray(T[] array) {
        this.array = array;
    }

    public T[] getArray() {
        return array;
    }

    public void setArray(T[] array) {
        this.array = array;
    }

    public void print() {
        for (T t : array) {
            System.out.println(t);
        }
    }

    public static void main(String[] args) {
        
        Integer[] numbers = { 10, 20, 30, 40};
        GenericArray<Integer> g = new GenericArray<>(numbers);
        g.print();

        String[] names = {"Saiful", "Rahim", "Karim"};
        GenericArray<String> g1 = new GenericArray<>(names);
        g1.print();

        GenericArray<Double> g2 = new GenericArray<>();
        g2.setArray(new Double[]{10.5, 20.5, 30.5, 40.5});
        g2.print();

        System.out.println("Generic Array Size: " + g2.getArray().length);
    }
}
