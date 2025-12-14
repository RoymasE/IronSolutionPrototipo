package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BoletaVista extends JFrame {

    public BoletaVista(String cliente, String fecha, String metodoPago,
                       List<Object[]> productos, double subtotal, double igv, double total) {

        setTitle("Boleta de Venta");
        setSize(450, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // --- Encabezado ---
        JLabel titulo = new JLabel("BOLETA DE VENTA", SwingConstants.CENTER);
        titulo.setFont(new Font("Consolas", Font.BOLD, 20));
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        titulo.setForeground(new Color(25, 118, 210));
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(10));

        // --- Información general ---
        JTextArea info = new JTextArea(
                "Cliente: " + cliente + "\n" +
                "Fecha: " + fecha + "\n" +
                "Método de pago: " + metodoPago
        );
        info.setFont(new Font("Consolas", Font.PLAIN, 14));
        info.setEditable(false);
        info.setBackground(Color.WHITE);
        info.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.add(info);
        panel.add(Box.createVerticalStrut(10));

        // --- Tabla de productos ---
        String[] columnas = {"Producto", "Cant.", "P. Unit.", "Subtotal"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        tabla.setFont(new Font("Consolas", Font.PLAIN, 13));
        tabla.getTableHeader().setFont(new Font("Consolas", Font.BOLD, 13));
        tabla.getTableHeader().setBackground(new Color(25, 118, 210));
        tabla.getTableHeader().setForeground(Color.WHITE);

        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245));
                setHorizontalAlignment(column > 0 ? RIGHT : LEFT);
                return this;
            }
        });

        for (Object[] fila : productos) modelo.addRow(fila);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Productos"));
        panel.add(scroll);
        panel.add(Box.createVerticalStrut(10));

        // --- Resumen ---
        JPanel resumen = new JPanel(new GridLayout(3, 2, 10, 5));
        resumen.setBackground(Color.WHITE);

        resumen.add(new JLabel("Subtotal:", SwingConstants.LEFT));
        resumen.add(new JLabel(String.format("S/ %.2f", subtotal), SwingConstants.RIGHT));

        resumen.add(new JLabel("IGV (18%):", SwingConstants.LEFT));
        resumen.add(new JLabel(String.format("S/ %.2f", igv), SwingConstants.RIGHT));

        JLabel lblTotal = new JLabel("TOTAL A PAGAR:", SwingConstants.LEFT);
        lblTotal.setFont(new Font("Consolas", Font.BOLD, 16));
        lblTotal.setForeground(new Color(25, 118, 210));
        resumen.add(lblTotal);

        JLabel valTotal = new JLabel(String.format("S/ %.2f", total), SwingConstants.RIGHT);
        valTotal.setFont(new Font("Consolas", Font.BOLD, 16));
        valTotal.setForeground(new Color(25, 118, 210));
        resumen.add(valTotal);

        panel.add(resumen);
        panel.add(Box.createVerticalStrut(10));

        // --- Pie de boleta ---
        JLabel pie = new JLabel("¡Gracias por su compra!", SwingConstants.CENTER);
        pie.setFont(new Font("Consolas", Font.ITALIC, 14));
        pie.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(pie);

        add(panel);
        setVisible(true);
    }
}
