package komunikator.serwer;

public class Message {
    private String content;
    private String timestamp;
    private String sender;
    private String receiver;

    public Message(String content, String timestamp, String sender, String receiver) {
        this.content = content;
        this.timestamp = timestamp;
        this.sender = sender;
        this.receiver = receiver;
    }

    public String getContent() {
        return content;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getSender() {
        return sender;
    }

    public String getReceiver() {
        return receiver;
    }
}
