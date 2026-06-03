import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

class TCPClient {
    public static void main(String[] args) {

        try {

            // Connect to server
            Socket socket = new Socket("localhost", 5000);

            System.out.println("Connected to Server.");

            // Output stream to server
            PrintWriter serverOutput =
                    new PrintWriter(socket.getOutputStream(), true);

            // Input stream from server
            BufferedReader serverInput =
                    new BufferedReader(
                            new InputStreamReader(socket.getInputStream()));

            // Send message to server
            serverOutput.println("Hello from Client!");

            // Read server response
            String response = serverInput.readLine();

            System.out.println("Server: " + response);

            // Close resources
            serverInput.close();
            serverOutput.close();
            socket.close();

        } catch (Exception e) {

            System.out.println("Client Error: " + e.getMessage());
        }
    }
}