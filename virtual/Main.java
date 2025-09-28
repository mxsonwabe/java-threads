import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // How many 'tasks' we want to simulate
        var maxRounds = 100_000;

        // start timer
        long begin = System.nanoTime();
        System.out.println("Starting Virtual Threads Application...");

        // create thread safe counter
        var counter = new AtomicInteger();

        // create a task to execute in virtual thread
        Runnable task = () -> {
            // System.out.printf("Entering v_thread:\n\t%s\n", Thread.currentThread());
            try {
                Thread.sleep(5_000);
            } catch (InterruptedException e) {
                throw new AssertionError();
            }

            // System.out.printf("Exiting v_thread:\n\t%s\n", Thread.currentThread());
            counter.incrementAndGet();
        };

        var threads = IntStream.range(0, maxRounds)
            .mapToObj(i -> Thread.ofVirtual().unstarted(task))
            .toList();

        for (Thread thread : threads) {
            thread.start();
        }
        for (Thread thread : threads) {
            thread.join();
        }

        long end = System.nanoTime();
        System.out.printf("Time taken: %d seconds\n", (end - begin) / 1_000_000_000);
        System.out.printf("Rounds done: %d\n", counter.get());
    }
}
