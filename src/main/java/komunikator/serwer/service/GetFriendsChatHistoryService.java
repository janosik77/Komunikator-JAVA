package komunikator.serwer.service;

import komunikator.serwer.ChatHistoriesObj;
import komunikator.serwer.ChatHistory;
import komunikator.serwer.KomunikatorDatabase;
import komunikator.serwer.Message;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class GetFriendsChatHistoryService {


    private KomunikatorDatabase database;


    public GetFriendsChatHistoryService(KomunikatorDatabase database ){
        this.database = database;
    }


    public ChatHistoriesObj getAllMessagesFromFriends(String login, int friendId) {
        ChatHistoriesObj chatHistoriesObj = null;
        try {
            int userId = database.getByUsernameFromUser(login).getInt("id");
            ResultSet allFriends = database.getFriendsByuserId(userId);

            ArrayList<Message> messages = new ArrayList<>();
            ArrayList<ChatHistory> chatHistories = new ArrayList<>();

                String friendName = allFriends.getString("login");
                ResultSet friendMessages = database.getAllMessagesByFriendIds(userId, friendId);

                while (friendMessages.next()) {
                    String content = friendMessages.getString("content");
                    String timestamp = friendMessages.getString("timestamp");
                    String sender = friendMessages.getString("sender_Login");
                    String receiver = friendMessages.getString("receiver_Login");
                    Message message = new Message(content, timestamp, sender , receiver);
                    messages.add(message);
                }

                ChatHistory chatHistory = new ChatHistory(friendName, friendId,messages);
                chatHistories.add(chatHistory);
            chatHistoriesObj = new ChatHistoriesObj(chatHistories);


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return chatHistoriesObj;
    }



}
