package org.example.thread;

public class ThreadByRunnableJava8 {

    public static void main(String[] args) throws InterruptedException {
        Runnable task = () ->{
            while (true) {

                try {
                    Thread.sleep(200);
                    System.out.println(Thread.currentThread().getName());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        Thread t1 = new Thread(task);

        Thread t2 = new Thread(() -> {
            while (true) {

                try {
                    Thread.sleep(200);
                    System.out.println("    " + Thread.currentThread().getName());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        t1.setName("ping");
        t1.start();
        //t1.setPriority(9);
       // System.out.println("t1 thread :"+t1.getName() +" priority :"+t1.getPriority());
        //t2.setPriority(Thread.MAX_PRIORITY);
        t2.setName("pong");
        t2.start();
        //Thread.yield();
        //t2.join();
        //System.out.println("Main thread :"+Thread.currentThread().getName() +" priority :"+Thread.currentThread().getPriority());
    }
}
