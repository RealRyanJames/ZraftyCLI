package MathFunctions;

import java.util.Random;

public class Mth {
    public static double _num1 = 10;
    public static double _num2 = 5;

    public Mth(double num1, double num2) {
        _num1 = num1;
        _num2 = num2;
    }

    public static double Number_1() {
        Random r = new Random();
        return r.nextInt((int) _num1, (int) _num2);
    }

    public static double Number_2() {
        Random r = new Random();
        return r.nextInt((int) _num1, (int) _num2);
    }

    public static double Add(double a, double b) {
        return a + b;
    }

    public static double Sub(double a, double b) {
        return a - b;
    }

    public static double Mul(double a, double b) {
        return a * b;
    }

    public static double Divide(double a, double b) {
        return a / b;
    }
}
