package komunikator.klient;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ChatPanel extends JDialog  {

    private JPanel mainPanel;
    private JPanel controls;
    private  JPanel buttonsPanel;
    private JTextArea chatBox;
    private JTextField chatInput;
    private JButton send;
    private JButton save;
    private String title;
    private ClientPanel presentPanel;
    private String chatOwner;

    // konstruktor klasy ChatPanel
    public ChatPanel(ClientPanel clientPanel, String title, String chatOwner){
        super(clientPanel, title, true);
        this.title = title;
        this.chatOwner = chatOwner;
//        observer.attachSubscriber(this);
        this.presentPanel = clientPanel;
        init();
    }
    // inicjalizuje okno czatu
    private void init () {
        setModalityType(ModalityType.MODELESS);
      setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(500,400);
        setResizable(false);

        createComponents();
        buildWindow();
        setListeners();

        setVisible(true);
    }
   // buduje okno czatu
    private void buildWindow () {
        add(mainPanel);
        mainPanel.setLayout(new BorderLayout());
        mainPanel.add(new JScrollPane(chatBox), BorderLayout.CENTER);
        chatBox.setEditable(false);
        mainPanel.add(controls, BorderLayout.SOUTH);
        controls.setLayout(new BorderLayout());
        controls.add(chatInput, BorderLayout.CENTER);
        controls.add(buttonsPanel, BorderLayout.EAST);
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.X_AXIS));
        buttonsPanel.add(send);
        buttonsPanel.add(save);
    }

    // tworzy komponenty okna czatu
    private void createComponents () {
        this.mainPanel = new JPanel();
        this.controls = new JPanel();
        this.buttonsPanel = new JPanel();
        this.chatBox = new JTextArea();
        this.chatInput = new JTextField();
        this.send = new JButton("Send");
        this.save = new JButton("Save");
    }

    // ustawia listenery dla przycisków
    private void setListeners () {
        send.addActionListener(e -> {
            if(!chatInput.getText().isEmpty() && !chatInput.getText().isBlank())
                sendMessage();
        });
        save.addActionListener(e -> {
            saveConversation();
        });

    }

    // zapisuje konwersację do pliku
    private void saveConversation () {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Choose a directory to save your conversation");
        fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            File conversationFile = new File(fileToSave.getAbsolutePath() + "/" + title + "_conversation.txt");

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(conversationFile))) {
                writer.write(chatBox.getText());
                JOptionPane.showMessageDialog(this, "Conversation saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Failed to save conversation!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

    }

    // wysyła wiadomość do innego klienta i dodaje ją do okna czatu
    private void sendMessage () {
        String message = chatInput.getText();
        chatBox.append(getTimeStamp()+ " You: " + message + "\n");
        chatInput.setText("");
        ClientConnection.sendMessageOtherClient(message,getTimeStamp() , this.chatOwner, this.title);
    }
    // odbiera wiadomość od innego klienta i dodaje ją do okna czatu
    public void reciveMessage(String timeStamp, String sender, String message) {
        chatBox.append(timeStamp + " " + sender + ": " + message + "\n");
    }
    // zwraca czas w formacie HH:mm
    private String getTimeStamp() {
        LocalTime currentTime = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        String formattedTime = currentTime.format(formatter);
        return formattedTime;
    }

}
