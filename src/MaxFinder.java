public class MaxFinder {

    public static int findMax(int a, int b) {
        return (a > b) ? a : b;
    }

    public static double findMax(double a, double b) {
        return (a > b) ? a : b;
    }

    public static void main(String[] args) {
        int maxInt = findMax(10, 25);
        double maxDouble = findMax(5.6, 3.9);

        System.out.println("Maximum (int): " + maxInt);
        System.out.println("Maximum (double): " + maxDouble);
    }
}
