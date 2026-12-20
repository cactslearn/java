import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {

        int port = 5000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {

            System.out.println("Server waiting for client...");

            try (Socket socket = serverSocket.accept();
                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(socket.getInputStream()));
                    PrintWriter out = new PrintWriter(
                            socket.getOutputStream(), true)) {

                System.out.println("Client connected!");

                String message = in.readLine();
                System.out.println("Client says: " + message);

                out.println("Hello Client! Message received.");

            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
