package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import Modelo.Producto;

public class InventarioVista extends FormBase {

    private JLabel lblTotalProductos, lblValorTotal;

    public InventarioVista(Color naranja, Color azul, Color fondo) {
        super();
        setLayout(new BorderLayout(10, 10));
        setBackground(fondo);

        // ---------- TÍTULO ----------
        JLabel titulo = new JLabel("Gestión de Inventario", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(azul);
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(titulo, BorderLayout.NORTH);

        // ---------- PANEL CENTRAL: BÚSQUEDA + TABLA  ----------
        String[] columnas = {"ID", "Código", "Nombre", "Proveedor", "Stock", "Precio Unit.", "Valor Total"};
        JPanel panelCentro = crearPanelCentro(columnas, "Listado de Productos", azul, azul, fondo);

        // Cambiar texto de etiqueta de búsqueda
        ((JLabel) ((JPanel) panelCentro.getComponent(0)).getComponent(0)).setText("Buscar producto:");
        add(panelCentro, BorderLayout.CENTER);

        // ---------- PANEL INFERIOR ----------
        JPanel inferior = new JPanel(new BorderLayout());
        inferior.setBackground(fondo);

        // ---- Resumen de inventario ----
        JPanel resumen = new JPanel(new GridLayout(2, 2, 10, 5));
        resumen.setBackground(new Color(245, 245, 245));
        resumen.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        resumen.setPreferredSize(new Dimension(350, 80));

        JLabel lblProd = new JLabel("Total de productos:");
        lblProd.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblTotalProductos = new JLabel("0");
        lblTotalProductos.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JLabel lblValor = new JLabel("Valor total del inventario:");
        lblValor.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblValorTotal = new JLabel("S/ 0.00");
        lblValorTotal.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblValorTotal.setForeground(azul);

        resumen.add(lblProd);
        resumen.add(lblTotalProductos);
        resumen.add(lblValor);
        resumen.add(lblValorTotal);
        inferior.add(resumen, BorderLayout.WEST);

        // ---- Botones ----
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        botones.setBackground(fondo);

        btnEditar = new BotonBase("Editar Producto", naranja, Color.WHITE);
        btnEliminar = new BotonBase("Eliminar Producto", new Color(200, 50, 50), Color.WHITE);

        botones.add(btnEditar);
        botones.add(btnEliminar);

        inferior.add(botones, BorderLayout.EAST);
        add(inferior, BorderLayout.SOUTH);
    }

    // ---------- CARGAR DATOS ----------
    public void cargarTabla(List<Producto> productos) {
        modelo.setRowCount(0);
        double valorTotal = 0;

        for (Producto p : productos) {
            double subtotal = p.getPrecio() * p.getStock();
            valorTotal += subtotal;
            modelo.addRow(new Object[]{
                p.getId(),
                p.getCodigo(),
                p.getNombre(),
                p.getProveedor(),
                p.getStock(),
                String.format("S/ %.2f", p.getPrecio()),
                String.format("S/ %.2f", subtotal)
            });
        }

        lblTotalProductos.setText(String.valueOf(productos.size()));
        lblValorTotal.setText(String.format("S/ %.2f", valorTotal));
    }

    // ---------- OBTENER ID SELECCIONADO ----------
    public int obtenerIdSeleccionado() {
        int fila = tabla.getSelectedRow();
        return fila == -1 ? -1 : (int) modelo.getValueAt(fila, 0);
    }
}
