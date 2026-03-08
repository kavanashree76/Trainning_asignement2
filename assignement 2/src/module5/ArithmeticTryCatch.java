package module5;
import java.util.Scanner;
public class ArithmeticTryCatch {
    public static void main(String[] args) {
        int a, b, result;
        char op;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number");
        a=sc.nextInt();
        System.out.println("enter operator(+,-,*,/);");
        op= sc.next().charAt(0);
        System.out.println("enter second number:");
        b=sc.nextInt();
        try{
            switch(op){
                case'+':
                    result = a+b;
                    System.out.println("Result="+result);
                    break;
                case'-':
                    result = a-b;
                    System.out.println("Result="+result);
                    break;
                case'*':
                    result = a*b;
                    System.out.println("Result="+result);
                    break;
                case'/':
                    result = a/b;
                    System.out.println("Result="+result);
                    break;
                default:
                    System.out.println("invalid operator");
            }
        }
        catch(ArithmeticException e){
            System.out.println("error:division by zero is not allowed.");
        }
        sc.close();


    }
}
