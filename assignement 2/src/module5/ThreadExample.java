package module5;
class MyThread extends Thread{
    public void run(){
        System.out.println("thread is running");
    }
}
public class ThreadExample {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}
