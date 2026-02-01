package org.example.thread;

import java.util.concurrent.atomic.AtomicInteger;

public class VolatileVsAtomicDemo {

    // Volatile counter
    private static volatile int volatileCounter = 0;

    // Atomic counter
    private static AtomicInteger atomicCounter = new AtomicInteger(0);

    /*
    * 🔑 volatile
- Definition: A keyword in Java that ensures visibility of changes to a variable across threads.
- Guarantee: When one thread updates a volatile variable, other threads immediately see the updated value.
- Limitation: It does not guarantee atomicity. Multiple operations (like increment x++) are not atomic even if x is volatile.
- Use case: Good for simple flags or state variables where you only need visibility, not atomic compound operations.

    * */

    /*
    * 🔑 AtomicInteger
- Definition: A class in java.util.concurrent.atomic package that provides atomic operations on integers.
- Guarantee: Ensures both visibility and atomicity for operations like increment, decrement, compare-and-set.
- Implementation: Uses CAS (Compare-And-Swap) at the JVM level for lock-free thread safety.
- Use case: Perfect for counters, sequence generators, or any integer value that multiple threads update concurrently.

    * */

    /*
    - Use volatile when you only need to ensure visibility of a single write/read (e.g., a stop flag in a thread).
- Use AtomicInteger when multiple threads will update the value concurrently and you need atomic operations (e.g., request counters, IDs).

     */

    public static void main(String[] args) throws InterruptedException {
        int numberOfThreads = 100;
        int incrementsPerThread = 1000;

        Thread[] threads = new Thread[numberOfThreads];

        // Test with volatile
        for (int i = 0; i < numberOfThreads; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < incrementsPerThread; j++) {
                    volatileCounter++; // NOT atomic
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }
        System.out.println("Expected volatileCounter = " + (numberOfThreads * incrementsPerThread));
        System.out.println("Actual volatileCounter   = " + volatileCounter);

        // Reset threads for atomic test
        threads = new Thread[numberOfThreads];

        for (int i = 0; i < numberOfThreads; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < incrementsPerThread; j++) {
                    atomicCounter.incrementAndGet(); // Atomic operation
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }
        System.out.println("Expected atomicCounter   = " + (numberOfThreads * incrementsPerThread));
        System.out.println("Actual atomicCounter     = " + atomicCounter.get());
    }
}
