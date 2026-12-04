// create a java program to creat an error by dividing a value by0 and handling it using arithmetic exception
// output should be :  arithmetic exception thrown
//:java.lang.arithmeticExpression / xero
// : Out of the block


public class ExcepTest {
    public static void main(String[] args) {
        try {
            int a = 30, b = 0;
            int c = a / b; // This will throw ArithmeticException
            System.out.println("Result: " + c);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic exception thrown");
            System.out.println(e);
        }
        System.out.println("Out of the block");
    }
}


