package org.example.thread;

public class ThreadByRunnable implements Runnable{
    @Override
    public void run() {
        //for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(500);
                System.out.println("child thread :"+Thread.currentThread().getName());
                System.out.println("Child Thread group :"+Thread.currentThread().getThreadGroup());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
     //   }
    }

    public static void main(String[] args) throws InterruptedException {
        ThreadByRunnable threadByRunnable = new ThreadByRunnable();
        Thread t1 = new Thread(threadByRunnable);
        t1.start();
        t1.join();

        System.out.println("Main thread :"+Thread.currentThread().getName());
        System.out.println("Thread group :"+Thread.currentThread().getThreadGroup());
    }
}
