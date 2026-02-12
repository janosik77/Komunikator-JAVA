package komunikator.klient;

import komunikator.klient.observer.Observer;
import komunikator.klient.observer.Subscriber;

import javax.swing.*;
import java.awt.*;

//Ta klasa tworzy okienko logowania i obsługuje logowanie użytkownika
public class LoginDialog extends JDialog implements Subscriber {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private boolean succeeded;

    public LoginDialog(Frame parent) {
        super(parent, "Login", true);
        //Dodaj ten obiekt jako subskrybenta obserwatora
        observer.attachSubscriber(this);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints cs = new GridBagConstraints();

        cs.fill = GridBagConstraints.HORIZONTAL;

        JLabel lbUsername = new JLabel("Username: ");
        cs.gridx = 0;
        cs.gridy = 0;
        cs.gridwidth = 1;
        panel.add(lbUsername, cs);

        usernameField = new JTextField(20);
        cs.gridx = 1;
        cs.gridy = 0;
        cs.gridwidth = 2;
        panel.add(usernameField, cs);

        JLabel lbPassword = new JLabel("Password: ");
        cs.gridx = 0;
        cs.gridy = 1;
        cs.gridwidth = 1;
        panel.add(lbPassword, cs);

        passwordField = new JPasswordField(20);
        cs.gridx = 1;
        cs.gridy = 1;
        cs.gridwidth = 2;
        panel.add(passwordField, cs);

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        loginButton = new JButton("Login");

        JPanel bp = new JPanel();
        bp.add(loginButton);

        getContentPane().add(panel, BorderLayout.CENTER);
        getContentPane().add(bp, BorderLayout.PAGE_END);

        pack();
        setResizable(false);
        setLocationRelativeTo(parent);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (authenticate(usernameField.getText(), new String(passwordField.getPassword()))) {
                    succeeded = true;
                    dispose(); // Zamknij okno dialogowe po pomyślnym logowaniu
                } else {
                    JOptionPane.showMessageDialog(LoginDialog.this,
                            "Invalid username or password",
                            "Login",
                            JOptionPane.ERROR_MESSAGE);
                    usernameField.setText("");
                    passwordField.setText("");
                    succeeded = false;
                }
            }
        });
    }
    //Tworzy listener dla przycisku logowania z obsługą zdarzenia kliknięcia
    private void createListener () {

        loginButton.addActionListener((event) -> {
            try {
                if (authenticate(usernameField.getText(), new String(passwordField.getPassword()))) {
                    succeeded = true;
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(LoginDialog.this,
                            "Invalid username or password",
                            "Login",
                            JOptionPane.ERROR_MESSAGE);
                    usernameField.setText("");
                    passwordField.setText("");
                    succeeded = false;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    //Zwraca informację o tym, czy logowanie się powiodło do metody głównej main dzieki czemu można zdecydować
    // czy wyświetlić panel główny czy nie
    public boolean isSucceeded() {
        return succeeded;
    }

    //Metoda autoryzująca użytkownika, metoda ta wysyła do serwera dane logowania i oczekuje na odpowiedź, poprzez
    // utworzenie nowego wątku ServerHandler, który będzie obserwował odpowiedzi serwera oraz
    // utworzenie obiektu ClientConnection, który będzie odpowiedzialny za wysyłanie danych do serwera
    private boolean authenticate(String username, String password) throws Exception {

        this.clientConnection = new ClientConnection(username, password);
        clientConnection.sendCredentials();

        this.serverhandler = new ServerHandler(clientConnection.in);
        serverhandler.start();

        synchronized (serverhandler) {
            serverhandler.wait();
        }
        if(!firstResponse) {
            this.username = clientConnection.getLogin();
            return true;
        }
        return false;
    }

    //Metoda wywoływana przez obserwatora, w przypadku odpowiedzi serwera
    //Jeśli odpowiedź jest równa "OK" to znaczy, że logowanie się powiodło
    @Override
    public void prompt(String response) {
        if (response.equals("OK")) {
            System.out.println("Login successful");
            firstResponse = false;
        }
    }
}