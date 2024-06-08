package komunikator.serwer.service;

import komunikator.serwer.KomunikatorDatabase;
import komunikator.klient.model.request.NewMessage;

public class AddNewMessageService {


    private KomunikatorDatabase komunikatorDatabase;


    public AddNewMessageService(KomunikatorDatabase database) {
        this.komunikatorDatabase = database;
    }


    public void addMessage(NewMessage message){

        komunikatorDatabase.addMessage(
                message.getContent(), message.getSenderId(), message.getReceiverId()
        );

    }

}
