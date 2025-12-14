package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ReportesVista extends JPanel {

    public ReportesVista(Color naranja, Color azul, Color fondo) {
        setLayout(new BorderLayout(10, 10));
        setBackground(fondo);

        JLabel lblTitulo = new JLabel("Panel de Reportes - IronSolutions", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(azul);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelCentral = new JPanel(new GridLayout(2, 2, 30, 30));
        panelCentral.setBackground(fondo);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        panelCentral.add(crearTarjeta("Ventas", naranja, Color.WHITE));
        panelCentral.add(crearTarjeta("Inventario", azul, Color.WHITE));
        panelCentral.add(crearTarjeta("Clientes", new Color(60, 179, 113), Color.WHITE));
        panelCentral.add(crearTarjeta("Compras", new Color(255, 165, 0), Color.WHITE));

        add(panelCentral, BorderLayout.CENTER);

        JLabel lblInfo = new JLabel("Seleccione un reporte para analizar la gestión de la ferretería", SwingConstants.CENTER);
        lblInfo.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblInfo.setForeground(Color.DARK_GRAY);
        lblInfo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblInfo, BorderLayout.SOUTH);
    }

    private JPanel crearTarjeta(String titulo, Color colorFondo, Color colorTexto) {
        JPanel tarjeta = new JPanel();
        tarjeta.setBackground(colorFondo);
        tarjeta.setPreferredSize(new Dimension(220, 130));
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        tarjeta.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tarjeta.setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(colorTexto);

        tarjeta.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                tarjeta.setBackground(colorFondo.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                tarjeta.setBackground(colorFondo);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                mostrarReporteProfesional(tipoReporte(titulo));
            }
        });

        tarjeta.add(lblTitulo, BorderLayout.CENTER);
        return tarjeta;
    }

    private String tipoReporte(String tituloTarjeta) {
        switch (tituloTarjeta) {
            case "Ventas": return "Ventas";
            case "Inventario": return "Inventario";
            case "Clientes": return "Clientes";
            case "Compras": return "Compras";
        }
        return "";
    }

    private void mostrarReporteProfesional(String tipoReporte) {
        String[] columnas = {};
        Object[][] datos = {};
        String totalTexto = "";
        JPanel grafico = new JPanel();

        switch (tipoReporte) {
            case "Ventas":
                columnas = new String[]{"ID Venta", "Producto", "Cantidad", "Precio", "Total", "Mes"};
                datos = new Object[][]{
                        {"V001", "Taladro", 3, "$80", "$240", "Enero"},
                        {"V002", "Martillo", 10, "$15", "$150", "Enero"},
                        {"V003", "Tornillos", 100, "$0.1", "$10", "Enero"},
                        {"V004", "Taladro", 5, "$80", "$400", "Febrero"},
                        {"V005", "Martillo", 8, "$15", "$120", "Febrero"}
                };
                totalTexto = "Total Ventas: $920";

                grafico = new JPanel() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        super.paintComponent(g);
                        int base = getHeight() - 40; // base del gráfico
                        int margenX = 40;

                        // alturas de barras
                        int taladro = 50;
                        int martillo = 40;
                        int tornillos = 20;

                        g.setColor(Color.BLUE);
                        g.fillRect(margenX, base - taladro, 30, taladro);

                        g.setColor(Color.ORANGE);
                        g.fillRect(margenX + 50, base - martillo, 30, martillo);

                        g.setColor(Color.GREEN);
                        g.fillRect(margenX + 100, base - tornillos, 30, tornillos);

                        // etiquetas
                        g.setColor(Color.BLACK);
                        g.drawString("Taladro", margenX, base + 15);
                        g.drawString("Martillo", margenX + 50, base + 15);
                        g.drawString("Tornillos", margenX + 100, base + 15);
                    }
                };
                grafico.setPreferredSize(new Dimension(250, 200));
                break;

            case "Inventario":
                columnas = new String[]{"ID Producto", "Nombre", "Stock", "Precio", "Valor Total"};
                datos = new Object[][]{
                        {"P001", "Taladro", 5, "$80", "$400"},
                        {"P002", "Martillo", 12, "$15", "$180"},
                        {"P003", "Tornillos", 500, "$0.1", "$50"},
                        {"P004", "Cinta Métrica", 20, "$10", "$200"}
                };
                totalTexto = "Valor Total Inventario: $830";

                grafico = new JPanel() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        super.paintComponent(g);
                        int base = getHeight() - 40;
                        int margenX = 40;

                        int taladro = 50;
                        int martillo = 120;
                        int tornillos = 100;
                        int cinta = 80;

                        g.setColor(Color.BLUE); g.fillRect(margenX, base - taladro, 30, taladro);
                        g.setColor(Color.ORANGE); g.fillRect(margenX + 60, base - martillo, 30, martillo);
                        g.setColor(Color.GREEN); g.fillRect(margenX + 120, base - tornillos, 30, tornillos);
                        g.setColor(Color.MAGENTA); g.fillRect(margenX + 180, base - cinta, 30, cinta);

                        g.setColor(Color.BLACK);
                        g.drawString("Taladro", margenX, base + 15);
                        g.drawString("Martillo", margenX + 60, base + 15);
                        g.drawString("Tornillos", margenX + 120, base + 15);
                        g.drawString("Cinta", margenX + 180, base + 15);
                    }
                };
                grafico.setPreferredSize(new Dimension(300, 200));
                break;

            case "Clientes":
                columnas = new String[]{"ID Cliente", "Nombre", "Compras Totales", "Teléfono"};
                datos = new Object[][]{
                        {"C001", "Juan Pérez", "$400", "987654321"},
                        {"C002", "María López", "$250", "987654322"},
                        {"C003", "Carlos Díaz", "$150", "987654323"}
                };
                totalTexto = "Total Clientes: 3";

                grafico = new JPanel() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        super.paintComponent(g);
                        int base = getHeight() - 40;
                        int margenX = 40;

                        int juan = 100;
                        int maria = 60;
                        int carlos = 40;

                        g.setColor(Color.BLUE); g.fillRect(margenX, base - juan, 30, juan);
                        g.setColor(Color.ORANGE); g.fillRect(margenX + 60, base - maria, 30, maria);
                        g.setColor(Color.GREEN); g.fillRect(margenX + 120, base - carlos, 30, carlos);

                        g.setColor(Color.BLACK);
                        g.drawString("Juan", margenX, base + 15);
                        g.drawString("María", margenX + 60, base + 15);
                        g.drawString("Carlos", margenX + 120, base + 15);
                    }
                };
                grafico.setPreferredSize(new Dimension(300, 200));
                break;

            case "Compras":
                columnas = new String[]{"ID Compra", "Proveedor", "Producto", "Cantidad", "Precio", "Total", "Mes"};
                datos = new Object[][]{
                        {"CO001", "Ferretería A", "Taladro", 5, "$80", "$400", "Enero"},
                        {"CO002", "Ferretería B", "Martillo", 10, "$15", "$150", "Enero"},
                        {"CO003", "Ferretería A", "Tornillos", 200, "$0.1", "$20", "Febrero"}
                };
                totalTexto = "Total Compras: $570";

                grafico = new JPanel() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        super.paintComponent(g);
                        int base = getHeight() - 40;
                        int margenX = 40;

                        int proveedorA = 120;
                        int proveedorB = 50;

                        g.setColor(Color.BLUE); g.fillRect(margenX, base - proveedorA, 30, proveedorA);
                        g.setColor(Color.ORANGE); g.fillRect(margenX + 60, base - proveedorB, 30, proveedorB);

                        g.setColor(Color.BLACK);
                        g.drawString("A", margenX, base + 15);
                        g.drawString("B", margenX + 60, base + 15);
                    }
                };
                grafico.setPreferredSize(new Dimension(250, 200));
                break;
        }

        DefaultTableModel modelo = new DefaultTableModel(datos, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabla = new JTable(modelo);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.setFillsViewportHeight(true);
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? new Color(245, 245, 245) : Color.WHITE);
                }
                return c;
            }
        });

        JLabel lblTotal = new JLabel(totalTexto);
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTotal.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        JPanel panelReporte = new JPanel(new BorderLayout(10, 10));
        panelReporte.add(new JScrollPane(tabla), BorderLayout.CENTER);
        panelReporte.add(lblTotal, BorderLayout.SOUTH);
        panelReporte.add(grafico, BorderLayout.EAST);

        JOptionPane.showMessageDialog(this, panelReporte, "Reporte " + tipoReporte, JOptionPane.INFORMATION_MESSAGE);
    }
}
