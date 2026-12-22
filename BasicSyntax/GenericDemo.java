class ArrayPointer {
    public static <T extends Number> void printArray(T[] items) {
        for (T item : items) {
            System.out.println(item + " ");
        }
        System.out.println();
    }
}

public class GenericDemo<T> {
    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }

    public static void main(String[] args) {
        GenericDemo<String> name = new GenericDemo<>();
        name.set("Java");

        GenericDemo<Integer> num = new GenericDemo<>();
        num.set(45);
        int n = num.get();

        String[] words = { "One", "Two", "Three" };
        Integer[] numbers = { 1, 2, 3 };
        ArrayPointer.printArray(words);
        ArrayPointer.printArray(numbers);
    }
}
