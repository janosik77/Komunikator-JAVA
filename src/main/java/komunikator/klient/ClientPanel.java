package komunikator.klient;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Vector;


public class ClientPanel extends JFrame {

    private JButton add;
    private JButton delete;
    private JButton some;
    private JPanel mainPanel;
    private JPanel panelTop;
    private JPanel panelCenter;
    private JPanel panelIcon;
    private JPanel panelButtons;
    private Vector<String> friends = new Vector<>();
    private JList<String> friendsList;
    private JLabel icon;
    private ImageIcon userIcon;
    private JTextField searchField;
    ClientPanel() {
        init();
    }
    private void init(){
        this.setTitle("User Panel");
        this.setSize(350, 600);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);
        createComponents();
        buildWindow();
        setListeners();

        this.setVisible(true);
    }
    private void buildWindow(){
//        Panel Top
        panelTop.setLayout(new BorderLayout());
        panelTop.setPreferredSize(new Dimension(350, 75));
        panelTop.add(panelIcon, BorderLayout.WEST);
        panelTop.add(panelButtons, BorderLayout.CENTER);
        panelIcon.setLayout(new GridLayout(1, 1));
        panelIcon.setPreferredSize(new Dimension(75, 50));
        icon.setIcon(userIcon);
        panelIcon.add(icon);
        panelButtons.setLayout(new BoxLayout(panelButtons, BoxLayout.X_AXIS));
        panelButtons.add(Box.createHorizontalStrut(110));
        panelButtons.add(add);
        panelButtons.add(Box.createHorizontalStrut(15));
        panelButtons.add(delete);


//        Panel Center
        panelCenter.setLayout(new BorderLayout());
        searchField.setPreferredSize(new Dimension(350, 30));
        panelCenter.add(searchField, BorderLayout.NORTH);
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
    private void createComponents(){
        Image iconImage = new ImageIcon("src/Images/user.png").getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        userIcon = new ImageIcon(iconImage);
        friends.add("Friend 1");
        friends.add("Friend 2");
        friends.add("Friend 3");


        friendsList = new JList<>(friends);
        add = new JButton("Add");
        delete = new JButton("Delete");
        icon = new JLabel();
        mainPanel = new JPanel();
        panelTop = new JPanel();
        panelCenter = new JPanel();
        panelIcon = new JPanel();
        panelButtons = new JPanel();
        searchField = new JTextField();
    }

    private void setListeners(){
        add.addActionListener(e -> {
            String response = JOptionPane.showInputDialog(this, "Add friend", "Add friend", JOptionPane.INFORMATION_MESSAGE);
            if (response != null) {
                friends.add(response);
                friendsList.setListData(friends);
            }
        });
        delete.addActionListener(e -> {
            String response = JOptionPane.showInputDialog(this, "Delete friend", "Delete friend", JOptionPane.INFORMATION_MESSAGE);
            for (String friend : friends) {
                if(friend.equals(response)){
                    friends.remove(friend);
                    friendsList.setListData(friends);
                    break;
                }
            }
        });

        friendsList.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    String selectedUser = friendsList.getSelectedValue();
                    if (selectedUser != null) {
                        ChatPanel chatPanel = new ChatPanel(ClientPanel.this, selectedUser);
                    }
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginDialog loginDlg = new LoginDialog(null);
            loginDlg.setVisible(true);
            if (loginDlg.isSucceeded()) {
                new ClientPanel();
            } else {
                System.exit(0); // Zakończ program jeśli logowanie nie powiodło się
            }
        });
    }

}
