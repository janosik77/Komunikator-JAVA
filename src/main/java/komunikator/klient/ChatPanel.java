package komunikator.klient;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class ChatPanel extends JDialog{


    private JPanel mainPanel;
    private JPanel controls;
    private  JPanel buttonsPanel;
    private JTextArea chatBox;
    private JTextField chatInput;
    private JButton send;
    private JButton save;
    private String title;
    ClientPanel presentPanel;

    public ChatPanel(ClientPanel clientPanel, String title){
        super(clientPanel, title, true);
        this.title = title;
        this.presentPanel = clientPanel;
        init();
    }
    private void init () {
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(500,400);
        setResizable(false);

        createComponents();
        buildWindow();
        setListeners();

        setVisible(true);
    }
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


    private void createComponents () {
        this.mainPanel = new JPanel();
        this.controls = new JPanel();
        this.buttonsPanel = new JPanel();
        this.chatBox = new JTextArea();
        this.chatInput = new JTextField();
        this.send = new JButton("Send");
        this.save = new JButton("Save");
    }


    private void setListeners () {
        send.addActionListener(e -> {
            if(!chatInput.getText().isEmpty() && !chatInput.getText().isBlank())
                sendMessage();
        });
        save.addActionListener(e -> {
            saveConversation();
        });
    }
    private void saveConversation () {
        String storage = "src/conversationsStorage/";
        File file = new File(storage + title + "conversation.txt");
        if (!file.exists()){
            try {
                file.createNewFile();
                JOptionPane.showMessageDialog(this, "Zapisuję konwersację", "Konwersacja zapisana", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e){
                e.printStackTrace();
            }
        }

    }
    private void sendMessage () {
        String message = chatInput.getText();
        chatBox.append("You: " + message + "\n");
        chatInput.setText("");
    }
}
