package module5;
class A extends Thread{
    public void run(){
        for(int i=1;i<=5;i+=2)
            System.out.println("Thread1: "+i);
    }
}
class B extends Thread{
    public void run(){
        for(int i=2;i<=5;i+=2)
            System.out.println("Thread2: "+i);
    }
}
public class Q10 {
    public static void main(String[] args) {
        A t1 = new A();
        B t2 = new B();
        t1.start();
        t2.start();
    }
}
