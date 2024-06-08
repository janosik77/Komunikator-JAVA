package komunikator.serwer;

import com.fasterxml.jackson.databind.ObjectMapper;
import komunikator.klient.model.request.NewMessage;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.ArrayList;

public class ChatHistory {
    private String friendName;
    private int friendId;
    private ArrayList<Message> messages;

    public ChatHistory(String friendName, int friendId, ArrayList<Message> messages) {
        this.friendName = friendName;
        this.friendId = friendId;
        this.messages = messages;
    }

    public String getFriendName() {
        return friendName;
    }

    public int getFriendId() {
        return friendId;
    }

    public ArrayList<Message> getMessages() {
        return messages;
    }


    public static void main(String[] args) {
        try {
            Socket socket1 = new Socket("localhost", 6000);

            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket1.getOutputStream()));

            ObjectMapper objectMapper = new ObjectMapper();

            NewMessage message = new NewMessage();
            message.setContent("siema");
            message.setTaskId(1);
            message.setReceiverId(2);
            message.setSenderId(1);

            writer.write(objectMapper.writeValueAsString(message));

            writer.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
