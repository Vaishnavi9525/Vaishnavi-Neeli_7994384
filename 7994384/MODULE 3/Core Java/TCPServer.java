import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

class TCPServer {
    public static void main(String[] args) {

        try {

            // Create server socket
            ServerSocket serverSocket = new ServerSocket(5000);

            System.out.println("Server is waiting for client...");

            // Accept client connection
            Socket socket = serverSocket.accept();

            System.out.println("Client connected.");

            // Input stream from client
            BufferedReader clientInput =
                    new BufferedReader(
                            new InputStreamReader(socket.getInputStream()));

            // Output stream to client
            PrintWriter clientOutput =
                    new PrintWriter(socket.getOutputStream(), true);

            // Read message from client
            String clientMessage = clientInput.readLine();

            System.out.println("Client: " + clientMessage);

            // Send response to client
            clientOutput.println("Hello from Server!");

            // Close resources
            clientInput.close();
            clientOutput.close();
            socket.close();
            serverSocket.close();

        } catch (Exception e) {

            System.out.println("Server Error: " + e.getMessage());
        }
    }
}
