package org.example.thread;

public class InheritableTheadLocalClassDemo {

    public static void main(String[] args) {
        Thread parentThread = new ParentThread();

        parentThread.start();
    }
}

class ParentThread extends Thread{

    //static ThreadLocal<Integer> threadLocal = new ThreadLocal<>(); o/p --parent-100, child null

    //static InheritableThreadLocal<Integer> threadLocal = new InheritableThreadLocal<>();
     // o/p -- parent 100 child 100

    static InheritableThreadLocal<Integer> threadLocal = new InheritableThreadLocal<Integer>(){

        @Override
        protected Integer childValue(Integer parentValue) {
            return 200;
        }
    };
    // o/p -- parent 100 child 200
    @Override
    public void run() {
        Thread.currentThread().setName("Parent Thread");

        threadLocal.set(100);
        System.out.println(Thread.currentThread().getName() +" value :"+ParentThread.threadLocal.get());

        Thread childThread = new ChildThread();
        childThread.start();
    }
}

class ChildThread extends Thread{


    @Override
    public void run() {
        Thread.currentThread().setName("Child Thread");

        System.out.println(Thread.currentThread().getName() +" value :"+ParentThread.threadLocal.get());
    }
}
