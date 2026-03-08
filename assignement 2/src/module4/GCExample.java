package module4;

public class GCExample {
    protected void finalize() {
        System.out.println("garbage collection called");
    }

    public static void main(String[] args) {
        GCExample obj1=new GCExample();
        GCExample obj2=new GCExample();
        obj1 = null;
        obj2 = null;
        System.gc();
    }
}
