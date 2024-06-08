package komunikator.serwer;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class ChatServer {

    private HashMap<Integer, ClientHandler> clients = new HashMap<>();
    static final int PORT = 6000;
    static Socket socket = null;

    public static void main(String[] args) {
        ExecutorService service = Executors.newFixedThreadPool(10); // 10 wątków
        try{
            ServerSocket serverSocket = new ServerSocket(PORT);
            service.submit(() -> {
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
            });
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }



}
