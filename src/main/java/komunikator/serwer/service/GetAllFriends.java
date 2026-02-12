package komunikator.serwer.service;

import komunikator.klient.model.response.Friends;
import komunikator.serwer.KomunikatorDatabase;

public class GetAllFriends {


    private KomunikatorDatabase komunikatorDatabase;

    //Konstruktor inicjalizujący pole z komunikatorem do bazy danych
    public GetAllFriends(KomunikatorDatabase komunikatorDatabase) {
        this.komunikatorDatabase = komunikatorDatabase;
    }

    public Friends getFriends(int userId) throws Exception {
        this.komunikatorDatabase.getFriendsByuserId(userId);
    }

}


