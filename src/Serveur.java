import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Serveur {
    public static void main(String[] args) {
        int port = 5000;
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
        }

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur en écoute sur le port " + port + "...");
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connecté : " + clientSocket.getRemoteSocketAddress());
        } catch (IOException e) {
            System.err.println("Erreur réseau : " + e.getMessage());
        }
    }
}