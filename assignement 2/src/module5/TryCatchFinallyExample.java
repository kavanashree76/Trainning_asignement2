package module5;
import java.util.Scanner;
public class TryCatchFinallyExample {
    public static void main(String[] args) {
        int a=10;
        int b=0;
        int result;
        try{
            result = a/b;
            System.out.println("result="+result);
        }
        catch(ArithmeticException e){
            System.out.println("error:cannot divide by zero");
        }
        finally {
            System.out.println("finally block is always executed.");
        }
    }
}
