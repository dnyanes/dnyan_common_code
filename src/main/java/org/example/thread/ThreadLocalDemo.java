package org.example.thread;

public class ThreadLocalDemo  extends Thread{

    private static ThreadLocal gfg = new ThreadLocal() {
        protected Object initialValue()
        {
            return question--;
        }
    };

    private static int question = 15;

    public ThreadLocalDemo(String name) {
        super(name);
        start();
    }

    @Override
    public void run() {
        for (int i = 0; i < 2; i++)
            System.out.println(getName() + " " + gfg.get());
    }
}

class GFG {

    // Main driver method
    public static void main(String[] args)
    {

        // Creating threads inside main() method
        ThreadLocalDemo t1 = new ThreadLocalDemo("quiz1");
        ThreadLocalDemo t2 = new ThreadLocalDemo("quiz2");
    }
}
