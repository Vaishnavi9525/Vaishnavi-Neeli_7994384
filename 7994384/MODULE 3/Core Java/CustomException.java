import java.util.Scanner;

// Custom Exception Class
class InvalidAgeException extends Exception {

    // Constructor
    InvalidAgeException(String message) {
        super(message);
    }
}

class CustomException {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input age
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        try {

            // Check age
            if (age < 18) {
                throw new InvalidAgeException("Age must be 18 or above.");
            }

            System.out.println("Access Granted.");

        } catch (InvalidAgeException e) {

            // Display exception message
            System.out.println("Exception: " + e.getMessage());
        }

        sc.close();
    }
}
