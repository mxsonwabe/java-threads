# JEP 444: Virtual Threads (JDK 21)
Author: Ron Pressier & Alan Bateman
Owner: Alan Bateman
Discussion: loom/dev@openjdk.org

This feature is part of Project Loom, which is a project about making better-use
of modern day hardware (.i.e writing more performant java/ java for modern
architecture).
Loom discusses things like concurrency, parallelism, and scaling. Their agenda
is to figure out how Java can take advantage of these concepts.

## Summary
Introduce Virtual Threads to the Java platform. Virtual threads are lightweight
threads, that dramatically reduce the effort of writing, maintaining, and
observing high through-put concurrent applications.

## Goals
- Enable server application written in the simple thread-per-request style to
scale with near-optimal hardware utilization.
    - This is especially true, for application that are more I/O bound than CPU
      bound. If your request were already more CPU bound then they will most
    likely be already utilizing the hardware in a near-optimal way.
    - The old implementation of threads in java (physical threads) maps
    java-kernel threads at a ratio of 1:1. Because of this, that means request
    that are I/O are mapped to these limited kernel threads and use them to
    basically do "nothing" resulting in non-optimal hardware utilization.
    - This makes your programs run a lot slower because when doing IO the CPU
    remains idle, meaning request/task that could potentially be running in that
    CPU at that instant(of IO) are being delayed.
    - Virtual threads address this issue by abandoning this
    style/implementation, for a more favourable (to both IO and CPU bound tasks)
    implementation that now maps virtual-threads to kernel-threads at a ration
    of M:N.
    - ????? TODO: How is this actually implemented? Does it just make use of
    message queueing ? Forcing IO bound threads to Yield the CPU and "do" their
    IO on queue, allowing the simultaneous execution of tasks that perform both
    IO and CPU work.
- Enable the existing code that uses the java.lang.Threads API to adopt virtual
  threads with minimum code changes.
- Enable easy troubleshooting, debugging and profiling of virtual-threads using
  existing JDK tools.

