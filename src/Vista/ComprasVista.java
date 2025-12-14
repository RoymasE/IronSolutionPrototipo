package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class ComprasVista extends FormBase {

    private JComboBox<String> cmbProveedor, cmbProducto, cmbDocumento;
    private JSpinner spnCantidad, spnFecha;
    private JTextField txtCostoUnitario;
    private BotonBase btnRegistrarCompra, btnEliminarProducto, btnLimpiarTodo;
    private BotonBase btnNuevoProveedor, btnNuevoProducto;
    private JLabel lblSubtotal, lblIGV, lblTotal;

    public ComprasVista(Color naranja, Color azul, Color fondo) {
        setLayout(new BorderLayout(10, 10));
        setBackground(fondo);

        // ---------- TÍTULO ----------
        JLabel titulo = new JLabel("🛒 Registro de Compras", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(azul);
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(titulo, BorderLayout.NORTH);

        // ---------- FORMULARIO ----------
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(fondo);
        form.setBorder(BorderFactory.createTitledBorder("Datos de la Compra"));

        // Proveedor + botón nuevo
        cmbProveedor = new JComboBox<>(new String[]{
                "Seleccione proveedor...", "Ferremax S.A.", "Distribuidora Andina", "Materiales del Norte", "Tornillos Perú"
        });
        btnNuevoProveedor = new BotonBase("+", naranja, Color.WHITE);
        btnNuevoProveedor.setToolTipText("Nuevo proveedor");
        form.add(crearCampoConBoton("Proveedor:", cmbProveedor, btnNuevoProveedor));

        // Producto + botón nuevo
        cmbProducto = new JComboBox<>(new String[]{"Seleccione..."});
        btnNuevoProducto = new BotonBase("+", naranja, Color.WHITE);
        btnNuevoProducto.setToolTipText("Nuevo producto");
        form.add(crearCampoConBoton("Producto:", cmbProducto, btnNuevoProducto));

        // Tipo de documento
        cmbDocumento = new JComboBox<>(new String[]{"Factura", "Boleta"});
        form.add(crearCampoCombo("Tipo de documento:", cmbDocumento));

        // Fecha
        spnFecha = new JSpinner(new SpinnerDateModel(new Date(), null, null, java.util.Calendar.DAY_OF_MONTH));
        spnFecha.setEditor(new JSpinner.DateEditor(spnFecha, "dd/MM/yyyy"));
        form.add(crearCampoSpinner("Fecha de compra:", spnFecha));

        // Cantidad
        spnCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
        form.add(crearCampoSpinner("Cantidad:", spnCantidad));

        // Costo unitario
        txtCostoUnitario = new JTextField();
        form.add(crearCampoLargo("Costo unitario (S/):", txtCostoUnitario));

        add(form, BorderLayout.NORTH);

        // ---------- TABLA ----------
        String[] columnas = {"Proveedor", "Producto", "Cantidad", "Costo Unit.", "Subtotal"};
        JPanel centro = crearPanelCentro(columnas, "Detalle de Productos Comprados", azul, azul, fondo);
        add(centro, BorderLayout.CENTER);

        // ---------- RESUMEN ----------
        JPanel resumen = new JPanel(new GridLayout(3, 2, 10, 5));
        resumen.setBackground(new Color(245, 245, 245));
        resumen.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(BorderFactory.createLineBorder(azul, 2),
                        "Resumen de la Compra", 0, 0, new Font("Segoe UI", Font.BOLD, 14), azul),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        lblSubtotal = new JLabel("S/ 0.00");
        lblIGV = new JLabel("S/ 0.00");
        lblTotal = new JLabel("S/ 0.00");

        resumen.add(new JLabel("Subtotal:"));
        resumen.add(lblSubtotal);
        resumen.add(new JLabel("IGV (18%):"));
        resumen.add(lblIGV);
        JLabel lblTot = new JLabel("Total de compra:");
        lblTot.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTotal.setForeground(azul);
        resumen.add(lblTot);
        resumen.add(lblTotal);

        JPanel contenedorResumen = new JPanel(new BorderLayout());
        contenedorResumen.setOpaque(false);
        contenedorResumen.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
        contenedorResumen.add(resumen, BorderLayout.CENTER);
        add(contenedorResumen, BorderLayout.EAST);

        // ---------- BOTONES ----------
        btnAgregar = new BotonBase("Agregar producto", naranja, Color.WHITE);
        btnEliminarProducto = new BotonBase("Eliminar producto", Color.RED.darker(), Color.WHITE);
        btnLimpiarTodo = new BotonBase("Limpiar todo", Color.GRAY, Color.WHITE);
        btnRegistrarCompra = new BotonBase("Registrar compra", azul, Color.WHITE);

        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.setBackground(fondo);
        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminarProducto);
        panelBotones.add(btnLimpiarTodo);
        panelBotones.add(btnRegistrarCompra);

        add(panelBotones, BorderLayout.SOUTH);
    }

    // ---------- MÉTODOS AUXILIARES ----------
    private JPanel crearCampoConBoton(String etiqueta, JComboBox<String> combo, JButton boton) {
        JPanel panel = new JPanel(new BorderLayout(10, 5));
        panel.setBackground(new Color(250, 250, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setPreferredSize(new Dimension(180, 25));

        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(new Dimension(350, 28));
        combo.setBorder(BorderFactory.createLineBorder(new Color(210, 210, 210)));

        panel.add(lbl, BorderLayout.WEST);
        panel.add(combo, BorderLayout.CENTER);
        panel.add(boton, BorderLayout.EAST);
        return panel;
    }

    // ---------- GETTERS ----------
    public BotonBase getBtnRegistrarCompra() { return btnRegistrarCompra; }
    public BotonBase getBtnEliminarProducto() { return btnEliminarProducto; }
    public BotonBase getBtnLimpiarTodo() { return btnLimpiarTodo; }
    public BotonBase getBtnNuevoProveedor() { return btnNuevoProveedor; }
    public BotonBase getBtnNuevoProducto() { return btnNuevoProducto; }

    public JComboBox<String> getCmbProveedor() { return cmbProveedor; }
    public JComboBox<String> getCmbProducto() { return cmbProducto; }
    public JComboBox<String> getCmbDocumento() { return cmbDocumento; }
    public JSpinner getSpnCantidad() { return spnCantidad; }
    public JSpinner getSpnFecha() { return spnFecha; }
    public JTextField getTxtCostoUnitario() { return txtCostoUnitario; }
    public JLabel getLblSubtotal() { return lblSubtotal; }
    public JLabel getLblIGV() { return lblIGV; }
    public JLabel getLblTotal() { return lblTotal; }

    // ---------- MÉTODOS DE RESUMEN ----------
    public void limpiarCampos() {
        cmbProveedor.setSelectedIndex(0);
        cmbProducto.setSelectedIndex(0);
        cmbDocumento.setSelectedIndex(0);
        spnCantidad.setValue(1);
        txtCostoUnitario.setText("");
        spnFecha.setValue(new Date());
    }

    public void limpiarTabla() {
        getModelo().setRowCount(0);
        lblSubtotal.setText("S/ 0.00");
        lblIGV.setText("S/ 0.00");
        lblTotal.setText("S/ 0.00");
    }

    public void actualizarResumen(double subtotal) {
        double igv = subtotal * 0.18;
        double total = subtotal + igv;
        lblSubtotal.setText(String.format("S/ %.2f", subtotal));
        lblIGV.setText(String.format("S/ %.2f", igv));
        lblTotal.setText(String.format("S/ %.2f", total));
    }

    public String getFechaCompra() {
        Date fecha = (Date) spnFecha.getValue();
        return new SimpleDateFormat("dd/MM/yyyy").format(fecha);
    }
}
