package komunikator.serwer;

import java.util.ArrayList;

public class ChatHistoriesObj {
    private ArrayList<ChatHistory> chatHistories;

    public ChatHistoriesObj(ArrayList<ChatHistory> chatHistories) {
        this.chatHistories = chatHistories;
    }

    public ArrayList<ChatHistory> getChatHistory() {
        return chatHistories;
    }
}
