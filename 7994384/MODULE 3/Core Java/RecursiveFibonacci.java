import java.util.Scanner;

class RecursiveFibonacci {

    // Recursive method to find Fibonacci number
    static int fibonacci(int n) {

        // Base cases
        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        // Recursive call
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input value of n
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();

        // Check valid input
        if (n < 0) {
            System.out.println("Please enter a non-negative integer.");
        } else {

            // Display Fibonacci number
            System.out.println("Fibonacci number at position " + n + " is " + fibonacci(n));
        }

        sc.close();
    }
}

