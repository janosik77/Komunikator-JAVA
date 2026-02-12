package komunikator.klient;

import komunikator.resReqBuilders.Friend;

import java.util.Comparator;

//Klasa porównująca statusy przyjaciół w celu ich sortowania
public class FriendComparator implements Comparator<Friend> {
    @Override
    public int compare(Friend friend1, Friend friend2) {
        if (friend1.getStatus().equals("online") && friend2.getStatus().equals("offline")) {
            return -1;
        } else if (friend1.getStatus().equals("offline") && friend2.getStatus().equals("online")) {
            return 1;
        } else {
            return 0;
        }
    }
}
