package komunikator.serwer.service;

import komunikator.serwer.Credentials;
import komunikator.serwer.KomunikatorDatabase;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Authenticator {

    private KomunikatorDatabase database;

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