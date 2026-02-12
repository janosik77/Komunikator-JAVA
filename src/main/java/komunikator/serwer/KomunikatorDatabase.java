package komunikator.serwer;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Klasa odpowiedzialna za komunikację z bazą danych.
 */
public class KomunikatorDatabase {


    private DatabaseInstance databaseInstance;


    public KomunikatorDatabase () {
        this.databaseInstance = DatabaseInstance.getInstance();
    }

    //Metoda usuwająca znajomego z bazdy danych
    public int removeFriend(int userId, int friendId) throws SQLException {
        PreparedStatement statement = this.databaseInstance.connection().prepareStatement(
                "DELETE FROM friends WHERE user_id = ? AND friend_id = ?"
        );
        statement.setInt(1, userId);
        statement.setInt(2, friendId);

        return statement.executeUpdate();
    }
    //Metoda dodająca znajomego do bazy danych
    public void addFriend(int userId, int friendId) throws SQLException {
        PreparedStatement statement = this.databaseInstance.connection().prepareStatement(
                "INSERT INTO friends (user_id, friend_id) VALUES (?, ?)"
        );
        statement.setInt(1, userId);
        statement.setInt(2, friendId);

        statement.executeUpdate();
    }
    // Metoda szukająca użytkownika po loginie
    public ResultSet findByUsername(String username) throws SQLException {
        PreparedStatement statement = this.databaseInstance.connection().prepareStatement(
                "SELECT * FROM users WHERE login = ?"
        );
        statement.setString(1, username);

        return statement.executeQuery();
    }
    //Metoda zwracająca wszystkich znajomych użytkownika po jego id
    public ResultSet getFriendsByuserId(int userId) throws SQLException {
        String sql = "SELECT u.id, u.login " +
                "FROM users u " +
                "JOIN friends f ON u.id = f.friend_id " +
                "WHERE f.user_id = ?";
        PreparedStatement statement = this.databaseInstance.connection()
                .prepareStatement(sql);

        statement.setInt(1, userId);


        return statement.executeQuery();
    }

}