package org.example.thread;

class Pen{
    public synchronized void writeWithPenAndPaper(Paper paper){
        System.out.println(Thread.currentThread().getName() +" is using pen "+this+ " and trying to use paper "+paper);
        paper.finishWriting();
    }

    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName()+" finished using pen "+this);
    }
}

class Paper{
    public synchronized void writeWithPenAndPaper(Pen pen){
        System.out.println(Thread.currentThread().getName() +" is using paper "+this+ " and trying to use pen "+pen);
        pen.finishWriting();
    }

    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName()+" finished using paper "+this);
    }
}

class Task1 implements Runnable{

    private Pen pen;
    private Paper paper;

    public Task1(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {
       // to resolve deadlock, lock paper object using synchronized block
        synchronized (paper){
            pen.writeWithPenAndPaper(paper); //thread 1 locks pen trying to lock the paper
        }
        //pen.writeWithPenAndPaper(paper); //thread 1 locks pen trying to lock the paper
    }
}

class Task2 implements Runnable{

    private Pen pen;
    private Paper paper;

    public Task2(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {

        // to resolve deadlock lock pen object using synchronized block
        synchronized (pen){
            paper.writeWithPenAndPaper(pen); //thread 2 locks paper trying to lock the pen
        }
        //paper.writeWithPenAndPaper(pen); //thread 2 locks paper trying to lock the pen
    }
}

public class DeadlockDemo {

    public static void main(String[] args) {
        Pen pen = new Pen();
        Paper paper = new Paper();

        Thread thread1 = new Thread(new Task1(pen, paper), "Thread-1");
        Thread thread2 = new Thread(new Task2(pen, paper), "Thread-2");

        thread1.start();
        thread2.start();
    }
}
