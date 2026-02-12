package komunikator.serwer;
import com.fasterxml.jackson.databind.ObjectMapper;
import komunikator.resReqBuilders.Message;
import komunikator.serwer.service.Authenticator;
import komunikator.serwer.service.GetAllFriends;

import java.io.*;
import java.net.Socket;
import java.sql.ResultSet;
import java.util.Objects;

// Klasa obsługująca wątek klienta
public class ClientHandler extends Thread {
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    //obiekt komunikatora bazy danych

    public static KomunikatorDatabase database = new KomunikatorDatabase();
    //obiekt do mapowania obiektów na JSON
    private ObjectMapper objectMapper = new ObjectMapper();
    private Integer userId;
    private ConnectedClient connectedClient;

    //Konstruktor odbiera gniazdo klienta i tworzy strumienie wejścia i wyjścia
    ClientHandler(Socket socket) {
        this.socket = socket;

        CreateStreams();
    }
    //Metoda tworząca strumienie wejścia i wyjścia
    private void CreateStreams() {
        try {
            OutputStream outStream = socket.getOutputStream();
            out = new PrintWriter(outStream, true);
            InputStream inStream = socket.getInputStream();
            in = new BufferedReader(new InputStreamReader(inStream));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    //Metoda obsługująca wątek klienta
    public void run() {
        try {
            String clientInput;
            while ((clientInput = in.readLine()) != null) {
                serve(clientInput);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    //Metoda obsługująca komunikację z klientem
    public void serve(String input) throws Exception {

        //Jeśli klient wysłał komunikat z danymi logowania
        if (input.contains("$credentials$")) {
            input = input.replace("$credentials$", "");
            Credentials credentials = objectMapper.readValue(input, Credentials.class);

            this.userId = new Authenticator(this.database).authorize(credentials);

            if(this.userId == null) {
                out.println("Invalid credentials");
                return;
            }

            this.connectedClient = new ConnectedClient(credentials.getLogin(), this.out, userId, this.socket);

            if (Objects.isNull(this.userId)) {
                throw new Exception();
            }
            out.println("OK");
            connectedClient.addClient();

        // Jeśli klient wysłał komunikat z informacją że jest zalogowany
        } else if (input.contains("$LoggedIn$")) {
            System.out.println("User logged in");
            printFriends(this.userId);
        // Jeśli klient wysłał komunikat z wiadomością do innego użytkownika
        } else if (input.contains("$message$")) {
            input = input.replace("$message$", "");
            Message message = objectMapper.readValue(input, Message.class);
            ConnectedClient connectedClient = ConnectedClient.clients.get(message.getReceiver());

            String forwardMessage = objectMapper.writeValueAsString(message);
            PrintWriter printWriter = connectedClient.getOut();
            printWriter.println("$message$" + forwardMessage);

        // Jeśli klient wysłał komunikat z prośbą o listę znajomych
        } else if (input.contains("$friends$")) {
            for (ConnectedClient client : ConnectedClient.clients.values()) {
                if (this.socket.equals(client.getSocket())) {
                    printFriends(client.getUserId());
                }
            }
        // Jeśli klient wysłał komunikat z prośbą o dodanie znajomego
        } else if (input.contains("$addFriend$")) {
            input = input.replace("$addFriend$", "");
            ResultSet friend = database.findByUsername(input);
            if (!friend.next()) {
                out.println("$addFriend$ User not found");
            } else {
                int friendId = friend.getInt("id");
                int userId = 0;
                for (ConnectedClient client : ConnectedClient.clients.values()) {
                    if (this.socket.equals(client.getSocket())) {
                        userId = client.getUserId();
                    }
                }
                database.addFriend(userId, friendId);
                out.println("$addFriend$ Friend added");

                printFriends(userId);

//                ConnectedClient connectedClient = ConnectedClient.clients.get(input);
//                String forwardMessage = objectMapper.writeValueAsString(new GetAllFriends(this.database).getFriends(friendId));
//                PrintWriter printWriter = connectedClient.getOut();
//                printWriter.println("$friends$" + forwardMessage);
            }
        // Jeśli klient wysłał komunikat z prośbą o usunięcie znajomego
        } else if (input.contains("$removeFriend$")) {

            input = input.replace("$removeFriend$", "");
            ResultSet friend = database.findByUsername(input);
            if (!friend.next()) {
                out.println("$removeFriend$ User not found");
            } else {
                int friendId = friend.getInt("id");
                database.removeFriend(userId, friendId);
                out.println("$removeFriend$ Friend removed");

            }
                printFriends(userId);
        // Jeśli klient wysłał komunikat z informacją że się wylogował
        } else if (input.contains("$LoggedOut$")) {
            this.connectedClient.removeClient();
        } else {
            throw new Exception();
        }
    }
    //Metoda ogólnego urzytku do wysyłania listy znajomych do klienta
    private void printFriends (Integer usrId) throws Exception {
        out.println("$friends$" + objectMapper.writeValueAsString(
                new GetAllFriends(this.database).getFriends(usrId)));
    }

}



