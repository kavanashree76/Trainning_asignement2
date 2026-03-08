package module5;
class MyException extends Exception{
    public MyException(String message)
    {
        super(message);
    }
}
public class CustomExceptionExample {
    public static void main(String[] args) {
        try{
            throw new MyException("this is a custom exception");
        }
        catch(MyException e){
            System.out.println(e.getMessage());
        }
    }
}
