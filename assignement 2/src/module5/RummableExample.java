package module5;
class MyRunnable implements Runnable{
    public void run(){
        System.out.println("thread using runnable interface");
    }
}
public class RummableExample {
    public static void main(String[] args) {
        MyRunnable obj=new MyRunnable();
        Thread t1=new Thread(obj);
        t1.start();


    }
}
