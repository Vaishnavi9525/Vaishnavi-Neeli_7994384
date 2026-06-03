import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class ExecutorServiceExample {
    public static void main(String[] args) {

        // Create thread pool with 3 threads
        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        // List to store Future objects
        List<Future<Integer>> futures = new ArrayList<>();

        // Submit Callable tasks
        for (int i = 1; i <= 5; i++) {

            int number = i;

            Callable<Integer> task = () -> {

                // Simulate computation
                int result = number * number;

                System.out.println(
                        "Processing number: " + number);

                return result;
            };

            // Submit task
            Future<Integer> future = executor.submit(task);

            futures.add(future);
        }

        // Retrieve results
        System.out.println("\nResults:");

        for (Future<Integer> future : futures) {

            try {

                Integer result = future.get();

                System.out.println(result);

            } catch (Exception e) {

                System.out.println(
                        "Error: " + e.getMessage());
            }
        }

        // Shutdown executor
        executor.shutdown();
    }
}
