package komunikator.resReqBuilders;

// Klasa reprezentująca wiadomość, wspolna dla klienta i serwera. W przypadku uruchamiania serwera lub klienta
// na innym hostingu należy skopiować dla klienta i serwera tę klasę, aby uniknąć błędów związanych z niezgodnością.

public class Message {
    private String content;
    private String timestamp;
    private String sender;
    private String receiver;

    public Message(){}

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
