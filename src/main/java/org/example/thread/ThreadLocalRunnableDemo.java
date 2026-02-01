package org.example.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadLocalRunnableDemo {

    public static void main(String[] args) throws InterruptedException {
        //Runnable runnable = new SimpleRunnable();

        Runnable runnable = new TheadLocalRunnable();

        /*Thread t1 = new Thread(runnable, "First Thread");
        Thread t2 = new Thread(runnable, "Second Thread");

        t1.start();
        t1.join();
        t2.start();
        t2.join();*/

        /*ExecutorService es = Executors.newSingleThreadExecutor();
        es.submit(runnable);  //pool-1-thread-1 5
        es.submit(runnable); // pool-1-thread-1 10*/
        //after call remove() method we got expected o/p
        // pool-1-thread-1 5
        // pool-1-thread-1 5

        ExecutorService es = Executors.newFixedThreadPool(2);
        es.submit(runnable);
        es.submit(runnable);

       // o/p--pool-1-thread-1 5
        //pool-1-thread-2 5
    }

}

class TheadLocalRunnable implements Runnable{
/*
in case of ThreadLocal value assigned to t1 thread is not used by
t2 thread to increment the count.

t1 thread has separate copy of TheadLocal variable
and t2 thread has separate copy of TheadLocal variable.
 */
    private ThreadLocal<Counter> counter = ThreadLocal.withInitial(Counter::new);

    @Override
    public void run() {

        try {
            for (int i = 0; i < 5; i++) {
                counter.get().increment();
            }

            System.out.println(Thread.currentThread().getName() + " " + counter.get().getCount());
        } finally {
            counter.remove();
        }
        // O/p
        /*
        First Thread 5
        Second Thread 5
         */
    }
}

class SimpleRunnable implements Runnable{
/*
this is normal java thread process, in this case value assigned to t1 thread is used by
t2 thread to increment the count.
 */
    private Counter counter = new Counter();
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            counter.increment();
        }

        System.out.println(Thread.currentThread().getName() +" "+counter.getCount());

        // O/p
        /*
        First Thread 5
        Second Thread 10
         */
    }
}

class Counter {
    int count = 0;

    public void increment(){
        count++;
    }

    public int getCount(){
        return count;
    }
}