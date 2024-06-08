package komunikator.klient;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.net.Socket;

public class ClientConnection extends Thread {
    private static final int PORT = 6000;
    private static final String HOST = "localhost";
    private String LOGIN;
    private String PASSWORD;

    public PrintWriter out;
    public BufferedReader in;


    public ClientConnection(String login, String password) {
        connectToServer();
        this.LOGIN = login;
        this.PASSWORD = password;
    }

    private void connectToServer() {
        try {
            Socket socket = new Socket(HOST, PORT);
            System.out.println("Connected to server");
            createStreams(socket);

            if(sendCredentials()) {
                createStreams(socket);
                ClientSession clientSession = new ClientSession(socket, this);
            } else {
                socket.close();
                System.out.println("Connection closed");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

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

    private boolean sendCredentials() {
        ObjectMapper objectMapper = new ObjectMapper();
        String credentialsJson;
        try {
            credentialsJson = objectMapper.writeValueAsString(new Credentials(this.LOGIN, this.PASSWORD));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        out.println(credentialsJson);
        System.out.println(objectMapper);
        boolean outCome = false;
        try{
        String response;
            while((response = in.readLine()) != null) {
                if(response.equals("OK")) {
                    System.out.println("Logged in");
                    outCome = true;
                } else {
                    System.out.println(response);
                    outCome = false;
                }
            }
            out.close();
            in.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        return outCome;
    }
}

class Credentials {
    private String login;
    private String password;
    public Credentials( String login, String password) {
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


