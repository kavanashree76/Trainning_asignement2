package module5;
class AgeException extends Exception
{
    AgeException(String message)
    {
        super(message);
    }
}
public class AgeCheck {
    public static void main(String[] args) {
        int age = 16;
        try
        {
            if (age < 18)
            {
                throw new AgeException("age is less than 18.not eligible.");
            }
            else
            {
                System.out.println("eligible. age is 18 or above");
            }
        }
        catch(AgeException e)
        {
            System.out.println("Exception: "+e.getMessage());
        }
    }
}
