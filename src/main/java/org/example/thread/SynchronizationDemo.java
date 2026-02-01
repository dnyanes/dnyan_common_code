package org.example.thread;

public class SynchronizationDemo {

    public static void main(String[] args) {

        Display d1=new Display();
        MyThreadSyncDemo t1=new MyThreadSyncDemo(d1,"dhoni");
        MyThreadSyncDemo t2=new MyThreadSyncDemo(d1,"yuvraj");
        t1.start();
        t2.start();
    }
}

class MyThreadSyncDemo extends Thread{

    private final Display d1;
    private final String name;

    public MyThreadSyncDemo(Display d1, String name){
        this.d1=d1;
        this.name=name;
    }

    @Override
    public void run() {
        d1.wish(name);
    }
}

class Display{
    private String name;

    public synchronized void wish(String name){
        for(int i=0;i<5;i++)
        {
            System.out.print("good morning:");
            try
            {
                Thread.sleep(1000);
            }
            catch (InterruptedException ignored)
            {}
            System.out.println(name);
        }
    }
}
