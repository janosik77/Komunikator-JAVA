package komunikator.klient.model.request;

import komunikator.serwer.RequestType;

public class NewMessage extends RequestType {


    public int receiverId;
    public int senderId;
    private String content;


    public int getReceiverId() {
        return receiverId;
    }

    public int getSenderId() {
        return senderId;
    }

    public String getContent() {
        return content;
    }

    public void setReceiverId(int receiverId) {
        this.receiverId = receiverId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setSenderId(int senderId) {
        this.senderId = senderId;
    }

    @Override
    public void setTaskId(int taskId) {
        super.setTaskId(taskId);
    }
}
