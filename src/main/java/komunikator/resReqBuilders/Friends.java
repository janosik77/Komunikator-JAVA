package komunikator.resReqBuilders;


import java.util.List;

// Klasa reprezentująca listę znajomych użytkownika. Wspólna dla klienta i serwera. W przypadku uruchamiania serwera na innym
// hostingu należy skopiować tę klasę do odpowiedniego pakietu serwera i klienta.
public class Friends {

    private List<Friend> friends;

    public Friends() {}

    public Friends(List<Friend> friends) {
        this.friends = friends;
    }

    public List<Friend> getFriends() {
        return friends;
    }


}
