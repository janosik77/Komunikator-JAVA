package komunikator.serwer;

// Klasa Credentials przechowuje dane logowania, głownie służy do rzutowania JSON na obiekt
public class Credentials{
    private String login;
    private String password;

    public Credentials( String login, String password) {
        this.login = login;
        this.password = password;
    }
    public Credentials( ) {}

    public String getLogin() {
        return login;
    }
    public String getPassword() {
        return password;
    }


}