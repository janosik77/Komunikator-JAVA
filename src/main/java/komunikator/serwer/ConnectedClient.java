package komunikator.serwer;

import com.fasterxml.jackson.databind.ObjectMapper;
import komunikator.serwer.service.GetAllFriends;

import java.io.PrintWriter;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

import static komunikator.serwer.ClientHandler.database;
// Klasa przechowująca informacje o połączonym kliencie
public class ConnectedClient {
    private String login;
    private PrintWriter out;
    private int userId;

    private Socket socket;
    // Mapa przechowująca połączonych klientów
    public static HashMap<String, ConnectedClient> clients = new HashMap<>();
    // Konstruktor tworzący klienta
    public ConnectedClient(String login, PrintWriter out, int userId, Socket socket) {
        this.login = login;
        this.out = out;
        this.userId = userId;
        this.socket = socket;
    }
    // Gettery i settery w tym synchornizowane metody dodające i usuwające klientów
    public String getLogin() {
        return login;
    }

    public PrintWriter getOut() {
        return out;
    }

    public int getUserId() {
        return userId;
    }

    public void removeClient() throws Exception {
        synchronized (clients) {
            clients.remove(this.login);
            sendMessageToAllClients("$friends$");
        }

    }

    public void addClient() throws Exception {
        synchronized (clients) {
            clients.put(login, this);
            sendMessageToAllClients("$friends$");
        }
    }
    // Metoda zwracająca socket klienta
    public Socket getSocket() {
        return socket;
    }
    // Metoda wysyłająca wiadomość do wszystkich klientów, użytkowana do wysyłania listy znajomych
    // po dodaniu lub usunięciu klienta z listy aktywnych
    public static void sendMessageToAllClients(String message) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();

        for (Map.Entry<String, ConnectedClient> entry : clients.entrySet()) {
            ConnectedClient client = entry.getValue();
            Integer clientId = client.getUserId();
            PrintWriter out = client.getOut();
            out.println(message + objectMapper.writeValueAsString(
                    new GetAllFriends(database).getFriends(clientId)));
            out.flush();
        }
    }
}
