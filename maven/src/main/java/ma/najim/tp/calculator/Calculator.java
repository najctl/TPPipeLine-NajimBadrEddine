package ma.najim.tp.calculator;

public final class Calculator {
    private Calculator() {
    }

    public static int add(int left, int right) {
        return left + right;
    }

    public static int subtract(int left, int right) {
        return left - right;
    }

    public static int multiply(int left, int right) {
        return left * right;
    }

    public static double divide(int left, int right) {
        if (right == 0) {
            throw new IllegalArgumentException("Divisor cannot be zero");
        }
        return (double) left / right;
    }
}
