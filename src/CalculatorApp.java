public class CalculatorApp {

    public static int calculateProduct(int num1, int num2) {
        return num1 * num2;
    }

    public static double calculateQuotient(double num1, double num2) {
        if (num2 == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return 0;
        }
        return num1 / num2;
    }

    public static void main(String[] args) {
        int product = calculateProduct(6, 4);
        double quotient = calculateQuotient(20.0, 5.0);

        System.out.println("Product: " + product);
        System.out.println("Quotient: " + quotient);
    }
}
