package module5;
class LifeCycle extends Thread{
    public void run(){
        System.out.println("thread running");
    }

    public static void main(String[] args) {
        LifeCycle t=new LifeCycle();
        System.out.println("state: " +t.getState());
        t.start();
        System.out.println("state after start: "+t.getState());
    }
}


