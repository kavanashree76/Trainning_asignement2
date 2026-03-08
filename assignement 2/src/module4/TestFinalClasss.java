package module4;
final class FinalClass{
    void display(){
        System.out.println("this is a final class");
    }
}
public class TestFinalClasss {
    public static void main(String[] args) {
        FinalClass obj = new FinalClass();
        obj.display();
    }
}
