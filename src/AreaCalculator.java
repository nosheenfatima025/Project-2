public class AreaCalculator {

    public static int calculateArea(int side) {
        return side * side;
    }

    public static int calculateArea(int length, int width) {
        return length * width;
    }

    public static void main(String[] args) {
        int squareArea = calculateArea(5);
        int rectangleArea = calculateArea(4, 7);

        System.out.println("Area of Square: " + squareArea);
        System.out.println("Area of Rectangle: " + rectangleArea);
    }
}
