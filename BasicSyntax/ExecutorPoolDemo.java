import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorPoolDemo {

    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(2);

        Future<Integer> total = pool.submit(() -> 15 + 27);
        System.out.println("Computed sum: " + total.get());
        System.out.println("Main thread");
        pool.shutdown();
    }
}
