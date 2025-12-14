package Vista;

import javax.swing.*;
import java.awt.*;

public class BotonBase extends JButton {
    public BotonBase(String texto, Color fondo, Color textoColor) {
        super(texto);
        setBackground(fondo);
        setForeground(textoColor);
        setFocusPainted(false);
        setFont(new Font("Segoe UI", Font.BOLD, 13));
        setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { setBackground(fondo.darker()); }
            @Override public void mouseExited(java.awt.event.MouseEvent e) { setBackground(fondo); }
        });
    }
}
