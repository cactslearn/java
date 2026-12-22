public class ThreadBasicDemo {
    public static void main(String[] args) throws Exception {
        Runnable task = () -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Worker: step " + i);
            }
        };
        Thread worker = new Thread(task);
        worker.start();
        Thread.sleep(20);
        System.out.println("Main: cotinue without waiting");
    }
}
