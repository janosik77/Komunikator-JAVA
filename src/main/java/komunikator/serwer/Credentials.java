package komunikator.serwer;

public class Credentials extends RequestType {
    private String login;
    private String password;
    public Credentials( String login, String password) {
        this.login = login;
        this.password = password;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

}