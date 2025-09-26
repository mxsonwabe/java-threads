/**
 * Virtual Threads
 * Description: A Simple "How To?" example
 */

void main() {
  // 1. Create a task to run in a virtual thread
  // A "Runnable" objcect in Java refers to an object that impelemnts the
  // functional method `run()`
  // The implmentation of this method is what get's passed to run/execute on the
  // `thread` and-is ran in a parallel fashion.
  Runnable task = () -> IO.println("Hello, VirtualThreads");

  // 2. Create the thread to run the task in, and start it immediately.
  Thread v_thread = Thread.startVirtualThread(task);

  // 3. On main-thread continue with program
  IO.println("Virtual Thread State: " + v_thread.getState());
}
