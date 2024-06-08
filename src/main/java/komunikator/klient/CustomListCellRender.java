package komunikator.klient;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

public class CustomListCellRender extends JLabel implements ListCellRenderer {

    private static final Dimension demensions = new Dimension(300, 75);

    public CustomListCellRender(){
        setOpaque(true);
        setPreferredSize(demensions);
    }

    @Override
    public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
        setText(value.toString());
        setFont(new Font("SansSerif", Font.PLAIN, 18));
        Color myColor = new Color(167,189,235);
        setBorder(new CompoundBorder(new MatteBorder(0,0,1,0,myColor), new EmptyBorder(0, 20, 0, 0)));

        if(isSelected) {
            setBackground(list.getSelectionBackground());
            setForeground(list.getSelectionForeground());
        } else {
            setBackground(list.getBackground());
            setForeground(list.getForeground());
        }
        return this;
    }


}
