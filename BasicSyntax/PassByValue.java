public class PassByValue {
    private static class Counter {
        int count;

        Counter(int count) {
            this.count = count;
        }
    }

    static void incrementPrimitive(int value) {
        value = value + 10;
    }

    static void mutateObject(Counter c) {
        c.count += 5;
    }

    static void reassignRefernce(Counter c) {
        c.count += 6;
        c = new Counter(99);
    }

    public static void main(String[] args) {
        int num = 10;
        incrementPrimitive(num);
        System.out.println("After Increment: " + num);

        Counter box = new Counter(1);
        mutateObject(box);
        System.out.println("After mutateObject: " + box.count);

        reassignRefernce(box);
        System.out.println("After reassignReference: " + box.count);
    }
}
