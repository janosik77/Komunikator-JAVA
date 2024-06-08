package komunikator.serwer;
import com.fasterxml.jackson.databind.ObjectMapper;
import komunikator.klient.model.request.NewMessage;
import komunikator.serwer.service.AddNewMessageService;
import komunikator.serwer.service.Authenticator;

import java.io.*;
import java.net.Socket;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class ClientHandler {
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private KomunikatorDatabase databaseRequests;

    ClientHandler(Socket socket) {
        this.socket = socket;
        databaseRequests = new KomunikatorDatabase();
        CreateStreams();
    }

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

    public void serve() {
        try {
            String clientInput = in.readLine();
            ObjectMapper objectMapper = new ObjectMapper();

            TaskIdDTO taskIdDTO = objectMapper.readValue(clientInput, TaskIdDTO.class);

            RequestType requestType = RequestTypeFactory.getRequestType(taskIdDTO, clientInput);

            KomunikatorDatabase database = new KomunikatorDatabase();

            if(requestType instanceof NewMessage) {
                new AddNewMessageService(database).addMessage((NewMessage) requestType);
            } else if (requestType instanceof  Credentials) {
                new Authenticator(database).authorize((Credentials) requestType);
            }

//            if (a != null) {
//                Authenticator authenticator = new Authenticator(databaseRequests);
//                boolean isAuthorized = authenticator.authorize(credentialsMapped);
//                if (isAuthorized) {
//                    out.println("OK");
//                    getAllMessagesFromFriends(credentialsMapped.getLogin());
//                } else {
//                    out.println("Invalid credentials");
//                    socket.close();
//                }
//            } else {
//                out.println("Invalid credentials");
//                socket.close();
//            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }




}



