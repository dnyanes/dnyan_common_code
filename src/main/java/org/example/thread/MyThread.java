package org.example.thread;

public class MyThread extends Thread{

    /*@Override
    public void start() {
        super.start();

        for (int i=0;i<10 ;i++){

            System.out.println("start method child thread started :"+i );
        }

    }*/

    @Override
    public void run() {
        for (int i=0;i<10 ;i++){

            System.out.println("child thread started :"+ this.getName() );
        }
    }

    public static void main(String[] args) throws InterruptedException {
        MyThread thread = new MyThread();
        thread.setName("child thread");
        thread.start();
        thread.join(5000);
        for (int i=0;i<10;i++){
            System.out.println("main thread :"+i);
        }

    }
}
