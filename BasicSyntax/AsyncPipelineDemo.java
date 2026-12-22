import java.util.concurrent.CompletableFuture;

public class AsyncPipelineDemo {
    public static void main(String[] args) {
        CompletableFuture<String> pipeline = CompletableFuture
                .supplyAsync(() -> "user-42")
                .thenApply(id -> "profile for " + id)
                .thenApply(String::toUpperCase);

        // CompletableFuture<Void> pipeline1 = CompletableFuture.runAsync(() -> {
        // System.out.println("Running background task...");
        // });

        System.out.println(pipeline.join());
        System.out.println("Main Thread");

    }
}
