package komunikator.klient;
import com.fasterxml.jackson.databind.ObjectMapper;
import komunikator.resReqBuilders.Message;

import java.io.*;
import java.net.Socket;

// Klasa ClientConnection odpowiada nawiązanie połączenia z serwerem i przesyłanie danych miedzy innymi autektykacja, wiadomości
public class ClientConnection {
    private static final int PORT = 6000;
    private static final String HOST = "localhost";
    private static Socket socket;
    private String login;
    private String password;

    public static  PrintWriter out;
    public static BufferedReader in;

    // konstruktor klasy ClientConnection
    public ClientConnection(String login, String password) {
        this.login = login;
        this.password = password;
        connectToServer();
    }
    // zamyka połączenie z serwerem
    public static void closeConnection() throws IOException {
        out.println("$LoggedOut$");
        out.close();
        in.close();
        socket.close();
    }
    //
    private void connectToServer() {
        try {
            this.socket = new Socket(HOST, PORT);
            System.out.println("Connected to server");
            createStreams(socket);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // tworzy strumienie wejścia i wyjścia
    private void createStreams(Socket socket) {
        try {
            InputStream inStream = socket.getInputStream();
            in = new BufferedReader(new InputStreamReader(inStream));
            OutputStream outStream = socket.getOutputStream();
            out = new PrintWriter(outStream, true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // wysyła dane autoryzacyjne
    public void sendCredentials() {
        ObjectMapper objectMapper = new ObjectMapper();
        String credentialsJson;
        try {
            credentialsJson = objectMapper.writeValueAsString(new Credentials(this.login, this.password));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        out.println("$credentials$"+credentialsJson);
    }
    // wysyła krótką wiadomość dp serwera
    public static void sendShortMessage(String message) {
        out.println(message);
    }

    // wysyła wiadomość do serwera aby przekazał ją innemu klientowi
    public static void sendMessageOtherClient(String message,String time, String login, String friend) {
        ObjectMapper objectMapper = new ObjectMapper();
        String messagetoOtherClient;
        try {
            messagetoOtherClient = objectMapper.writeValueAsString(new Message(message,time,login,friend));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        out.println( "$message$" + messagetoOtherClient);
    }

    public String getLogin() {
        return login;
    }
}





// Klasa tworzy obiekt Credentials, który przechowuje dane autoryzacyjne
class Credentials {
    private String login;
    private String password;
    public Credentials(String login, String password) {
        this.login = login;
        this.password = password;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

}


