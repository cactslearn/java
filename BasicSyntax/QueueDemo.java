import java.util.ArrayDeque;
import java.util.Queue;

public class QueueDemo {

    public static void main(String[] args) {
        Queue<String> checkoutLine = new ArrayDeque<>();

        checkoutLine.offer("Alice");
        checkoutLine.offer("Jasmin");
        checkoutLine.offer("Salama");

        System.out.println("next to be served: " + checkoutLine.peek()); // Will not remove the object
        System.out.println("Serving: " + checkoutLine.poll());
        System.out.println("Serving: " + checkoutLine.poll());

        checkoutLine.offer("Ruchi");
        System.out.println("Now at front: " + checkoutLine.peek());
        System.out.println("remaining in line: " + checkoutLine.size());
    }
}