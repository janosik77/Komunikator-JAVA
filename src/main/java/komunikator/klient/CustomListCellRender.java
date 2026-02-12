package komunikator.klient;

import komunikator.resReqBuilders.Friend;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

// Klasa która tworzy niestandardowy render dla elementów listy
public class CustomListCellRender extends JLabel implements ListCellRenderer<Friend> {

    private static final Dimension demensions = new Dimension(300, 75);

    public CustomListCellRender(){
        setOpaque(true);
        setPreferredSize(demensions);
    }

    @Override
    public Component getListCellRendererComponent(JList<? extends Friend> list, Friend value, int index, boolean isSelected, boolean cellHasFocus) {
        setText(value.toString());
        setFont(new Font("SansSerif", Font.PLAIN, 18));
        Color myColor = new Color(167, 189, 235);
        setBorder(new CompoundBorder(new MatteBorder(0, 0, 1, 0, myColor), new EmptyBorder(0, 20, 0, 0)));

        // Ustaw kolor czcionki na ciemno zielony dla statusu "online" i ciemny czerwony dla statusu "offline"
        if (value.getStatus().equals("online")) {
            setForeground(new Color(12, 114, 12)); // Ciemny zielony
        } else {
            setForeground(new Color(126, 21, 9)); // Ciemny czerwony
        }

        // Ustaw kolor tła i tekstu na podstawie zaznaczenia
        if (isSelected) {
            setBackground(list.getSelectionBackground());
            setForeground(list.getSelectionForeground());
        } else {
            setBackground(list.getBackground());
        }

        return this;
    }
}
