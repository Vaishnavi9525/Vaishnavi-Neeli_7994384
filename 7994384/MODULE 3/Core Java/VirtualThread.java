import java.util.ArrayList;
import java.util.List;

class VirtualThreads {

    public static void main(String[] args) throws InterruptedException {

        int numberOfThreads = 100000;

        List<Thread> virtualThreads = new ArrayList<>();

        // Start time
        long startTime = System.currentTimeMillis();

        // Create virtual threads
        for (int i = 0; i < numberOfThreads; i++) {

            int threadNumber = i;

            Thread vt = Thread.startVirtualThread(() -> {

                System.out.println(
                        "Virtual Thread: " + threadNumber);
            });

            virtualThreads.add(vt);
        }

        // Wait for all threads to complete
        for (Thread t : virtualThreads) {
            t.join();
        }

        // End time
        long endTime = System.currentTimeMillis();

        // Display execution time
        System.out.println("\nTotal Virtual Threads: "
                + numberOfThreads);

        System.out.println("Execution Time: "
                + (endTime - startTime) + " ms");
    }
}