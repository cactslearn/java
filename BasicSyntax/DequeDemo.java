import java.util.ArrayDeque;
import java.util.Deque;

public class DequeDemo {
    public static void main(String[] args) {
        Deque<String> dq = new ArrayDeque<>();
        dq.addLast("B");
        dq.addFirst("A");
        dq.addLast("C");
        System.out.println(dq);
        System.out.println(dq.removeFirst());
        System.out.println(dq.removeLast());
        System.out.println(dq);

        Deque<String> queue = new ArrayDeque<>();
        queue.offerLast("task 1");
        queue.offerLast("task 2");
        queue.offerLast("task 3");
        System.out.println(queue);
        System.out.println(queue.peekFirst());
        System.out.println(queue.pollFirst());
        System.out.println(queue.pollLast());
        System.out.println(queue);

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println(stack);
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack);
    }
}
