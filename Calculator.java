import java.util.*;
public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
}
public static void main(String[] args){
Calculator cal= new Calculator;
System.out.print(cal.add(3,4));
System.out.print(cal.sub(4,3));
System.out.print(cal.prod(3,2));
}