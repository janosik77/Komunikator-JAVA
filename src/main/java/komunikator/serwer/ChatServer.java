package komunikator.serwer;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Główna klasa serwera, otwiera port 6000 i nasłuchuje na połączenia oraz tworzy nowe wątki dla każdego klienta
public class ChatServer {

    private HashMap<Integer, ClientHandler> clients = new HashMap<>();
    static final int PORT = 6000;
    static Socket socket = null;

    public static void main(String[] args) {
        try(ServerSocket serverSocket = new ServerSocket(PORT)){
             while (true) {
                    try {
                        socket = serverSocket.accept();
                        ClientHandler clientHandler = new ClientHandler(socket);
                        clientHandler.serve();
                        System.out.println("New client connected");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }



}
