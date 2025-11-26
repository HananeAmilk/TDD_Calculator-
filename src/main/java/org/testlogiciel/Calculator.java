package org.testlogiciel;
public class Calculator {
    public int add(int a, int b) {
        return a+b;
    }
    public int substract(int a, int b) { return a - b; }

    public int multiply(int a, int b) { return a * b; }

    public int divide(int a, int b) {
        if (b == 0) throw new ArithmeticException("Cannot divide by zero");
        return a / b;
    }
    public int power(int a, int b) {
        int result = 1;
        for (int i = 0; i < b; i++) {
            result *= a;
        }
        return result;
    }
    public boolean isEven(int a) {
        if (a % 2 == 0) return true;
        else return false;
    }
    public int absoluteValue(int a) {
        if (a < 0) return -a ;
        else return a;
    }
    public int modulo(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Modulo by zero");
        }
        return a % b;
    }

}