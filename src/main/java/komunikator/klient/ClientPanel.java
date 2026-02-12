package komunikator.klient;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import komunikator.klient.observer.Observer;
import komunikator.klient.observer.Subscriber;
import komunikator.resReqBuilders.Friend;
import komunikator.resReqBuilders.Friends;
import komunikator.resReqBuilders.Message;


import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.util.*;
import java.util.List;

//Klasa reprezentująca panel klienta
public class ClientPanel extends JFrame implements Subscriber  {

    private JButton add;
    private JButton delete;
    private JPanel mainPanel;
    private JPanel panelTop;
    private JPanel panelCenter;
    private JPanel panelIcon;
    private JPanel panelButtons;

    private DefaultListModel<Friend> friendListModel;
    private JList<Friend> friendsList;
    private List<Friend> sortedFriends = new ArrayList<>();
//    private JList<String> friendsList;
//    private JLabel icon;
//    private ImageIcon userIcon;
//    private JTextField searchField;
    private Observer observer = Observer.getInstance();
    private String username;
    private JLabel helloUser;
    private ObjectMapper objectMapper = new ObjectMapper();

    // HashMap przechowujący aktywne okna czatu
    public static final Map<String, ChatPanel> activeChatPanels = new HashMap<>();
    // Konstruktor klasy ClientPanel
    ClientPanel(String username) {
        this.username = username;
        observer.attachSubscriber(this);
        init();
    }
    // Metoda inicjalizująca okno w tym metoda wysyłająca wiadomość do serwera o zalogowaniu się użytkownika
    private void init(){
        this.setTitle(username);
        this.setSize(350, 600);
//        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);
        createComponents();
        buildWindow();
        setListeners();

        this.setVisible(true);
        LoginDialog.clientConnection.sendShortMessage("$LoggedIn$");
    }

    // Metoda budująca okno
    private void buildWindow(){
//        Panel Top
        panelTop.setLayout(new BorderLayout());
        panelTop.setPreferredSize(new Dimension(350, 75));
        panelTop.add(panelIcon, BorderLayout.WEST);
        panelTop.add(panelButtons, BorderLayout.CENTER);

        helloUser.setText("<html><div style='text-align: center;'>Logged: <br><span style='color:blue;'>" + username + "</span></div></html>");
        helloUser.setFont(new Font("Arial", Font.PLAIN, 15));
        helloUser.setHorizontalAlignment(SwingConstants.CENTER);
        panelIcon.setLayout(new BoxLayout(panelIcon, BoxLayout.X_AXIS));
        panelIcon.add(Box.createHorizontalGlue());
        panelIcon.add(helloUser);
        panelIcon.add(Box.createHorizontalGlue());
        panelIcon.setPreferredSize(new Dimension(150, 50));
//        icon.setIcon(userIcon);

        panelButtons.setLayout(new BoxLayout(panelButtons, BoxLayout.X_AXIS));
        panelButtons.add(Box.createHorizontalGlue());
        panelButtons.add(add);
        panelButtons.add(Box.createHorizontalStrut(15));
        panelButtons.add(delete);
        panelButtons.add(Box.createHorizontalGlue());

//        Panel Center
        panelCenter.setLayout(new BorderLayout());
//        searchField.setPreferredSize(new Dimension(350, 30));
//        panelCenter.add(searchField, BorderLayout.NORTH);
        JScrollPane scrollPane = new JScrollPane(friendsList);
        panelCenter.add(scrollPane, BorderLayout.CENTER);
        panelCenter.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        friendsList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        friendsList.setCellRenderer(new CustomListCellRender());

        mainPanel.setLayout(new BorderLayout());
        mainPanel.add(panelTop, BorderLayout.NORTH);
        mainPanel.add(panelCenter, BorderLayout.CENTER);


        this.setContentPane(mainPanel);
    }

    // Metoda tworząca komponenty
    private void createComponents(){
//        Image iconImage = new ImageIcon("src/Images/user.png").getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
//        userIcon = new ImageIcon(iconImage);

        friendsList = new JList<>();
        friendListModel = new DefaultListModel<>();


        add = new JButton("Add");
        delete = new JButton("Delete");
//        icon = new JLabel();
        mainPanel = new JPanel();
        panelTop = new JPanel();
        panelCenter = new JPanel();
        panelIcon = new JPanel();
        panelButtons = new JPanel();
//        searchField = new JTextField();
        helloUser = new JLabel("Hello ");
    }

    //metoda ustawiająca listenery
    private void setListeners(){
        // Listener zamykający okno i zamykający połączenie z serwerem
        this.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                ClientConnection.sendShortMessage("$LoggedOut$");
                dispose();
                try {
                    ClientConnection.closeConnection();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                System.exit(0);
            }
        });
        // Listener dodający nowego przyjaciela poprzez zapytanie do serwera
        add.addActionListener(e -> {
            String friend = JOptionPane.showInputDialog(this, "Add friend", "Add friend", JOptionPane.INFORMATION_MESSAGE);
            if (friend != null) {
                ClientConnection.sendShortMessage("$addFriend$" + friend);
            }
        });
        // Listener usuwający przyjaciela poprzez zapytanie do serwera
        delete.addActionListener(e -> {
            String friend = JOptionPane.showInputDialog(this, "Delete friend", "Delete friend", JOptionPane.INFORMATION_MESSAGE);
            if (friend != null) {
                ClientConnection.sendShortMessage("$removeFriend$" + friend);
            }
        });
        // Listener obsługujący kliknięcie na przyjaciela zapewniający otwarcie okna czatu
        friendsList.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                    System.out.println("Selected user: " );
                if (e.getClickCount() == 2) {
                    String selectedUser = friendsList.getSelectedValue().getUsername();

                    if (selectedUser != null && !(friendsList.getSelectedValue().getStatus().contains("offline"))) {
                        if (activeChatPanels.containsKey(selectedUser)) {
                            ChatPanel existingPanel = activeChatPanels.get(selectedUser);
                            existingPanel.toFront();
                            existingPanel.setVisible(true);
                        } else {
                            ChatPanel chatPanel = new ChatPanel(ClientPanel.this, selectedUser, username);
                            activeChatPanels.put(selectedUser, chatPanel);
                        }
                    }
                for (Map.Entry<String, ChatPanel> entry : activeChatPanels.entrySet()) {
                    String username = entry.getKey();

                }
                }

            }
        });
    }
    // Metoda main startująca program
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginDialog loginDlg = new LoginDialog(null);
            loginDlg.setVisible(true);
            if (loginDlg.isSucceeded()) {
                new ClientPanel(loginDlg.username);
            } else {
                System.exit(0); // Zakończ program jeśli logowanie nie powiodło się
            }
        });
    }

    // Metoda obsługująca odpowiedzi serwera przez interfejs Subscriber
    @Override
    public void prompt(String response) {
        // Jeśli odpowiedź zawiera $friends$ to oznacza to, że serwer przesłał listę przyjaciół lub jej aktualizację
        if (response.contains("$friends$")) {
            response = response.replace("$friends$", "");
            Friends friends = null;
            try {
                friendListModel.removeAllElements();
                sortedFriends.clear();
                friends = this.objectMapper.readValue(response, Friends.class);
                Friend newFriend;
                for (Friend friend : friends.getFriends()) {
                    newFriend = new Friend(friend.getId(), friend.getUsername(), friend.getStatus());
//                    this.friendListModel.addElement(newFriend);
                    sortedFriends.add(newFriend);
                }
                sortedFriends.sort(new FriendComparator());
                sortedFriends.forEach(friendListModel::addElement);
            this.friendsList.setModel(friendListModel);
            friendsList.repaint();
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            // Jeśli odpowiedź zawiera $addFriend$ to oznacza to, że serwer przesłał informację o dodaniu przyjaciela
        } else if (response.contains("$addFriend$")) {
            response = response.replace("$addFriend$", "");
            JOptionPane.showMessageDialog(this, response, "Add friend", JOptionPane.INFORMATION_MESSAGE);
            // Jeśli odpowiedź zawiera $message$ to oznacza to, że serwer przesłał wiadomość od innego użytkownika
        } else if (response.contains("$message$")) {
            response = response.replace("$message$", "");
            try {
                Message message = objectMapper.readValue(response, Message.class);

                if (activeChatPanels.containsKey(message.getSender())) {
                    ChatPanel chatPanel = activeChatPanels.get(message.getSender());
                    chatPanel.reciveMessage(message.getTimestamp(), message.getSender(), message.getContent());
                    chatPanel.setVisible(true);
                } else {
                    ChatPanel chatPanel = new ChatPanel(ClientPanel.this, message.getSender(), username);
                    activeChatPanels.put(message.getSender(), chatPanel);
                    chatPanel.reciveMessage(message.getTimestamp(), message.getSender(), message.getContent());
                    chatPanel.setVisible(true);
                }
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            // Jeśli odpowiedź zawiera $removeFriend$ to oznacza to, że serwer przesłał informację o usunięciu przyjaciela
        }else if (response.contains("$removeFriend$")) {
            response = response.replace("$removeFriend$", "");
            JOptionPane.showMessageDialog(this, response, "Friend removed", JOptionPane.INFORMATION_MESSAGE);

        }

    }

}
