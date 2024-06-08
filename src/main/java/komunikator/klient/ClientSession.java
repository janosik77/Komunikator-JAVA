package komunikator.klient;

import java.net.Socket;

public class ClientSession {
    private final Socket socket;
    private final ClientConnection clientConnection;
    public ClientSession(Socket socket, ClientConnection clientConnection) {
        this.socket = socket;
        this.clientConnection = clientConnection;
    }
}
