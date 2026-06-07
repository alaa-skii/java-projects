package participation;

import java.io.*;
import java.net.*;

public class SimpleServer {
    public static void main(String[] args) {
        int port = 5000; // Â–« «·»Ê—  «·–Ì ”Ì” ﬁ»· «·« ’«·
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server is running on port " + port);

            while (true) {
                Socket client = serverSocket.accept(); // Ì‰ Ÿ— √Ì « ’«·
                System.out.println("New connection from " + client.getInetAddress());

                // ‰—”· —”«·… ··⁄„Ì·
                PrintWriter out = new PrintWriter(client.getOutputStream(), true);
                out.println("Hello from Java Server!");
                client.close(); // «€·«ﬁ «·« ’«·
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}