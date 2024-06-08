package komunikator.serwer;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class KomunikatorDatabase {


    private DatabaseInstance databaseInstance;


    public KomunikatorDatabase () {
        this.databaseInstance = DatabaseInstance.getInstance();
    }


    public void getAll(String tableName) throws SQLException {
        Statement statement = this.databaseInstance.connection().createStatement();
        ResultSet set = statement.executeQuery(String.format("SELECT * FROM %s", tableName));

        set.next();

        System.out.println(set.getInt("id"));
        System.out.println(set.getString("name"));
    }

    public ResultSet getById(String tableName, int id) throws SQLException {
        Statement statement = this.databaseInstance.connection().createStatement();
        ResultSet set = statement.executeQuery(String.format("SELECT * FROM %s WHERE id = %d", tableName, id));

        set.next();
        return set;
    }

    public ResultSet getByUsernameFromUser(String username) throws SQLException {
        Statement statement = this.databaseInstance.connection().createStatement();
        ResultSet set = statement.executeQuery(String.format("SELECT * FROM user WHERE login = %s", username));
        set.next();

        return set;
    }

//    public ResultSet getAllMessages(int userId) throws SQLException {
//        Statement statement = this.databaseInstance.connection().createStatement();
//        ResultSet set = statement.executeQuery(String.format("SELECT m.content, m.timestamp AS date_msg, u2.login FROM messages m " +
//                "JOIN chathistory ch ON m.chat_history_id = ch.id " +
//                "JOIN users u1 ON ch.conversant_1_id = u1.id " +
//                "JOIN users u2 ON ch.conversant_2_id = u2.id " +
//                "WHERE u1.id = %d OR u2.id = %d", userId, userId));
//        set.next();
//
//        return set;
//    }

    public ResultSet getAllMessagesByFriendIds(int userId, int friendId) throws SQLException {
        Statement statement = this.databaseInstance.connection().createStatement();
        ResultSet set = statement.executeQuery(String.format(
                "SELECT m.content, m.timestamp, " +
                        "CASE " +
                        "    WHEN ch.conversant_1_id = %d THEN u1.login " +
                        "    WHEN ch.conversant_1_id = %d THEN u1.login " +
                        "    ELSE u2.login " +
                        "END AS sender_login, " +
                        "CASE " +
                        "    WHEN ch.conversant_1_id = %d THEN u2.login " +
                        "    WHEN ch.conversant_1_id = %d THEN u2.login " +
                        "    ELSE u1.login " +
                        "END AS receiver_login " +
                        "FROM messages m " +
                        "JOIN chathistory ch ON m.chat_history_id = ch.id " +
                        "JOIN users u1 ON ch.conversant_1_id = u1.id " +
                        "JOIN users u2 ON ch.conversant_2_id = u2.id " +
                        "WHERE (ch.conversant_1_id = %d AND ch.conversant_2_id = %d) " +
                        "   OR (ch.conversant_1_id = %d AND ch.conversant_2_id = %d);",
                userId, friendId, userId, friendId, userId, friendId, friendId, userId
        ));
        set.next();

        return set;
    }

    public ResultSet getFriendsByuserId(int userId) throws SQLException {
        Statement statement = this.databaseInstance.connection().createStatement();
        ResultSet set = statement.executeQuery(String.format("SELECT u.login, u.id AS friend_id " +
                "FROM friends f " +
                "JOIN users u ON f.friend_id = u.id " +
                "WHERE f.user_id = %d", userId));
        set.next();

        return set;
    }



    public ResultSet getDatabaseMetaData() throws SQLException {
        return this.databaseInstance.connection().getMetaData().getTables(null, null, "%", new String[]{"TABLE"});
    }

    public void addMessage(String content, int senderId, int receiverId) {



    }
}