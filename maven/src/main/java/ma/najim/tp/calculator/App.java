package ma.najim.tp.calculator;

public final class App {
    private App() {
    }

    public static void main(String[] args) {
        System.out.println("Jenkins TP - Calculatrice");
        System.out.println("8 + 4 = " + Calculator.add(8, 4));
        System.out.println("8 - 4 = " + Calculator.subtract(8, 4));
        System.out.println("8 * 4 = " + Calculator.multiply(8, 4));
        System.out.println("8 / 4 = " + Calculator.divide(8, 4));
    }
}
