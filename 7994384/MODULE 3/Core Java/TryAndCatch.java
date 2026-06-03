import java.util.Scanner;

class TryCatchExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input two integers
        System.out.print("Enter first integer: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second integer: ");
        int num2 = sc.nextInt();

        try {

            // Division operation
            int result = num1 / num2;

            // Display result
            System.out.println("Result = " + result);

        } catch (ArithmeticException e) {

            // Handle division by zero
            System.out.println("Error: Division by zero is not allowed.");
        }

        sc.close();
    }
}