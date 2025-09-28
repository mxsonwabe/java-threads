/**
 * A simple program to show the implementation of the old threading model in
 * Java where 1-OS thread is mapped to 1-Java thread.
 * And how it perform for jobs/task that simulate IO bound operations with a
 * little bit of CPU work
 */

void main() throws InterruptedException {
  // Maximum number of `runs` to create => The number of task/jobs we want to
  // simulate running
  var maxRounds = 100_000;
  
  // start timer
  long begin = System.nanoTime();
  System.out.println("Starting Threads Application...");

  // create a thread safe variable to use in task simulation
  AtomicInteger counter = new AtomicInteger();

  // create a stream of integer from 0 to maxRounds => Used for the number of
  // threads we want to simulate
  var threads = IntStream.range(0, maxRounds)
      .mapToObj(i -> new Thread(() -> {
        // System.out.printf("Entering p_thread:\n\t%s\n", Thread.currentThread());
        // in each of the `maxRounds` threads "do" the following work
        try {
          Thread.sleep(5_000); // sleep to simulate some IO
        } catch (InterruptedException e) {
          throw new AssertionError(e);
        }
        
        // System.out.printf("Exiting p_thread:\n\t%s\n", Thread.currentThread());
        counter.incrementAndGet(); // simulate a bit of CPU work, Atomically get the counter, increment it, and
                                   // return it in the thread.
      }))
      .toList();
  for (Thread thread : threads) {
    // schedule thread to begin execution
    thread.start();
  }
  for (Thread thread : threads) {
    // wait for all threads to terminate
    thread.join();
  }

  // End timer
  long end = System.nanoTime();
  System.out.printf("Time taken: %d seconds\n", (end - begin) / 1_000_000_000);
  System.out.printf("Rounds done: %d\n", counter.get());
}
