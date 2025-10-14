import java.util.Scanner;
public class SumAndAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of values (n): ");
        int n = scanner.nextInt();
        
        if (n <= 0) {
            System.out.println("Please enter a positive number.");
            scanner.close();
            return;
        }
        
        double sum = 0.0;
        System.out.println("Enter " + n + " numbers:");
        
        for (int i = 1; i <= n; i++) {
            System.out.print("Number " + i + ": ");
            double num = scanner.nextDouble();
            sum += num;
        }
        
        double average = sum / n;
        System.out.println("\nResults:");
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        
        scanner.close();
    }
}
