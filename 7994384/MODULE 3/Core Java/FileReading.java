import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class FileReading {
    public static void main(String[] args) {

        try {

            // Open file
            File file = new File("output.txt");

            // Create Scanner for reading file
            Scanner reader = new Scanner(file);

            // Read and display file contents
            System.out.println("Contents of output.txt:");

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                System.out.println(line);
            }

            // Close reader
            reader.close();

        } catch (FileNotFoundException e) {

            // Handle file not found exception
            System.out.println("File not found.");
        }
    }
}

