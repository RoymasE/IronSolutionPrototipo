package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TablaBase extends JTable {
    public TablaBase(DefaultTableModel modelo, Color colorHeader) {
        super(modelo);
        setRowHeight(25);
        getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        getTableHeader().setBackground(colorHeader);
        getTableHeader().setForeground(Color.WHITE);
        getTableHeader().setReorderingAllowed(false);

        setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (isSelected) {
                    setBackground(new Color(200, 220, 240));
                    setForeground(Color.BLACK);
                } else {
                    setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245));
                    setForeground(Color.BLACK);
                }
                return this;
            }
        });
    }
}
