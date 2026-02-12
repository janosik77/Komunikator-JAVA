package komunikator.serwer.service;

import komunikator.serwer.Credentials;
import komunikator.serwer.KomunikatorDatabase;

import java.sql.ResultSet;
import java.sql.SQLException;
// Klasa odpowiedzialna za autoryzacje użytkownika w bazie danych
public class Authenticator {

    private KomunikatorDatabase database;

    // Konstruktor klasy przyjmujący jako argument obiekt komunikatora bazy danych
    public Authenticator(KomunikatorDatabase database) {
        this.database = database;
    }

    public boolean authorize(Credentials credentials) throws SQLException {

        ResultSet result = database.getByUsernameFromUser(credentials.getLogin());

        if(result.isBeforeFirst()) {
            return false;
        }

        String password = result.getString("password");

        return password.equals(credentials.getPassword());
    }

}