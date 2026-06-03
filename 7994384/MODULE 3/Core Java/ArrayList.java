import java.util.ArrayList;
import java.util.Scanner;

class ArrayListExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create ArrayList
        ArrayList<String> studentNames = new ArrayList<>();

        // Input number of students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        // Add names to ArrayList
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter student name " + i + ": ");
            String name = sc.nextLine();
            studentNames.add(name);
        }

        // Display names
        System.out.println("\nStudent Names:");

        for (String name : studentNames) {
            System.out.println(name);
        }

        sc.close();
    }
}
