import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class FileWriting {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input string
        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        try {

            // Create FileWriter object
            FileWriter writer = new FileWriter("output.txt");

            // Write data to file
            writer.write(text);

            // Close writer
            writer.close();

            System.out.println("Data has been written to output.txt");

        } catch (IOException e) {

            // Handle file errors
            System.out.println("An error occurred while writing to the file.");
        }

        sc.close();
    }
}