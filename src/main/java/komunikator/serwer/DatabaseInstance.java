package komunikator.serwer;

import java.sql.Connection;
import java.sql.DriverManager;

// Klasa DatabaseInstance jest singletonem, przechowuje połączenie z bazą danych
public class DatabaseInstance {

    private Connection connection;
    private static final DatabaseInstance databaseInstance = new DatabaseInstance();

    public DatabaseInstance() {
        try {
            this.connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/komunikator", "root", "");
            System.out.println(!this.connection.isClosed());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Connection connection() {
        return connection;
    }
    public static DatabaseInstance getInstance() {
        return databaseInstance;
    }
}
