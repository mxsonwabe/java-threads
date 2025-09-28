# LocalThreads Project

This project demonstrates the performance benefits of Java Virtual
Threads (introduced in JDK 21 via JEP 444) compared to traditional
platform threads for I/O-bound tasks.

## Overview

Traditional Java threads map 1:1 to OS kernel threads, limiting
scalability for I/O-bound applications where threads spend time
waiting. Virtual threads use an M:N mapping, allowing hundreds 
or thousands (even million) of virtual threads to run on fewer platform threads, improving hardware
utilization and throughput.

## Project Structure

• note.md: Detailed explanation of JEP 444 and Virtual Threads
goals.
• main.java: Simple example of creating and running a virtual
thread.
• physical/main.java: Benchmark using 100,000 platform threads
simulating I/O (5-second sleep) + CPU work.
• virtual/Main.java: Equivalent benchmark using virtual threads.

## How to Run

1. Ensure JDK 21+ is installed.
2. Compile and run each example:
 • javac physical/main.java && java physical.main
 • javac virtual/Main.java && java virtual.Main


## Expected Results

Virtual threads complete 100,000 tasks much faster (seconds vs.
minutes/hours) due to efficient scheduling during I/O waits,
showcasing better scalability for concurrent I/O-bound workloads.
