class MyThread extends Thread {

    public void run(){
        int i = 1;
        while (true) {
            System.out.println(i+" Hello");
            i++;
        }
    }
}

class MyRunnable implements Runnable {

    public void run(){
        int i = 1;
        while (true) {
            System.out.println(i+" Hello");
            i++;
        }
    }
}

public class mt{

    //Multi-Threading using Thread class

    // public static void main(String[] args) {

    //     MyThread mt = new MyThread();
    //     mt.start();
    //     int i = 1;
    //     while (true) {
    //         System.out.println(i+" World");
    //     }
    // }

    //Multi-Threading using Runnable interface
    public static void main(String[] args) {
        
        MyRunnable mr = new MyRunnable();
        Thread t = new Thread(mr);
        t.start();
        int i = 1;
        while (true) {
            System.out.println(i+" World");
        }
    }
}
