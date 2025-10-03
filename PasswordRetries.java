import java.util.Scanner;
public class PasswordRetries {
    public static void main(String[] args) {
        String correctPassword = "nosheen890";
        Scanner scanner = new Scanner(System.in);
        int attempts = 3;
        
        while (attempts > 0) {
            System.out.print("Enter password: ");
            String userInput = scanner.nextLine();
            
            if (userInput.equals(correctPassword)) {
                System.out.println("Login Successful!");
                break;
            } else {
                attempts--;
                if (attempts > 0) {
                    System.out.println("Incorrect password. You have " + attempts + " attempts left.");
                } else {
                    System.out.println("Account locked.");
                }
            }
        }
        
        scanner.close();
    }
}
