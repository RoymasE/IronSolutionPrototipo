package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Date;

public class VentasVista extends FormBase {

    private JTextField txtDniCliente;
    private JLabel lblNombreCliente, lblSubtotal, lblIGV, lblTotal;
    private JComboBox<String> cmbProductos, cmbPago;
    private JSpinner spnCantidad, spnFecha;
    private BotonBase btnGenerar;

    public VentasVista(Color naranja, Color azul, Color fondo) {
        setBackground(fondo);
        setLayout(new BorderLayout(10, 10));

        // ----------- Título -----------
        JLabel titulo = new JLabel("🧾 Registro de Ventas", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(azul);
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(titulo, BorderLayout.NORTH);

        // ----------- FORMULARIO -----------
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(fondo);
        form.setBorder(BorderFactory.createTitledBorder("Datos de la Venta"));

        // DNI cliente + nombre
        JPanel panelCliente = new JPanel(new BorderLayout(10, 5));
        panelCliente.setBackground(fondo);
        panelCliente.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JLabel lblDni = new JLabel("DNI Cliente:");
        lblDni.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblDni.setPreferredSize(new Dimension(180, 28));

        txtDniCliente = new JTextField();
        txtDniCliente.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtDniCliente.setPreferredSize(new Dimension(200, 28));
        txtDniCliente.setBorder(BorderFactory.createLineBorder(azul, 2));

        lblNombreCliente = new JLabel("Nombre: ...");
        lblNombreCliente.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblNombreCliente.setForeground(azul);
        lblNombreCliente.setPreferredSize(new Dimension(200, 28));

        JPanel campoCliente = new JPanel(new BorderLayout(5, 0));
        campoCliente.setBackground(fondo);
        campoCliente.add(txtDniCliente, BorderLayout.WEST);
        campoCliente.add(lblNombreCliente, BorderLayout.CENTER);

        panelCliente.add(lblDni, BorderLayout.WEST);
        panelCliente.add(campoCliente, BorderLayout.CENTER);
        form.add(panelCliente);

        // Producto
        cmbProductos = new JComboBox<>(new String[]{
            "Seleccione...", "Cemento 50kg", "Taladro 500W", "Clavos 1\"", "Pintura 1L"});
        form.add(crearCampoCombo("Producto:", cmbProductos));

        // Cantidad
        spnCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        form.add(crearCampoSpinner("Cantidad:", spnCantidad));

        // Fecha
        spnFecha = new JSpinner(new SpinnerDateModel());
        spnFecha.setEditor(new JSpinner.DateEditor(spnFecha, "dd/MM/yyyy"));
        form.add(crearCampoSpinner("Fecha de venta:", spnFecha));

        // Método de pago
        cmbPago = new JComboBox<>(new String[]{
            "Seleccione...", "Efectivo", "Tarjeta", "Yape / Plin"});
        form.add(crearCampoCombo("Método de pago:", cmbPago));

        add(form, BorderLayout.NORTH);

        // ----------- TABLA -----------
        String[] columnas = {"Cliente", "Producto", "Cantidad", "Precio Unit.", "Subtotal", "Método de pago", "Fecha"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabla = new TablaBase(modelo, azul);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Productos agregados"));
        add(scroll, BorderLayout.CENTER);

        // ----------- RESUMEN -----------
        JPanel resumen = new JPanel(new GridLayout(3, 2, 10, 5));
        resumen.setBackground(new Color(245, 245, 245));
        resumen.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(BorderFactory.createLineBorder(azul, 2),
                        "Resumen de la Venta", 0, 0,
                        new Font("Segoe UI", Font.BOLD, 14), azul),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        resumen.setPreferredSize(new Dimension(250, 130));

        lblSubtotal = new JLabel("S/ 0.00");
        lblIGV = new JLabel("S/ 0.00");
        lblTotal = new JLabel("S/ 0.00");

        resumen.add(new JLabel("Subtotal:"));
        resumen.add(lblSubtotal);
        resumen.add(new JLabel("IGV (18%):"));
        resumen.add(lblIGV);
        resumen.add(new JLabel("Total a pagar:"));
        resumen.add(lblTotal);

        JPanel contenedorResumen = new JPanel(new BorderLayout());
        contenedorResumen.setOpaque(false);
        contenedorResumen.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
        contenedorResumen.add(resumen, BorderLayout.CENTER);
        add(contenedorResumen, BorderLayout.EAST);

        // ----------- BOTONES -----------
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.setBackground(fondo);

        btnAgregar = new BotonBase("Agregar producto", naranja, Color.WHITE);
        btnGenerar = new BotonBase("Generar boleta", azul, Color.WHITE);
        btnEliminar = new BotonBase("Eliminar producto", Color.RED.darker(), Color.WHITE);
        btnLimpiar = new BotonBase("Limpiar todo", Color.GRAY, Color.WHITE);

        panelBotones.add(btnAgregar);
        panelBotones.add(btnGenerar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        add(panelBotones, BorderLayout.SOUTH);
    }

    // ----------- GETTERS -----------
    public JTextField getTxtDniCliente() {
        return txtDniCliente;
    }

    public JLabel getLblNombreCliente() {
        return lblNombreCliente;
    }

    public JComboBox<String> getCmbProductos() {
        return cmbProductos;
    }

    public JComboBox<String> getCmbPago() {
        return cmbPago;
    }

    public JSpinner getSpnCantidad() {
        return spnCantidad;
    }

    public JSpinner getSpnFecha() {
        return spnFecha;
    }

    public BotonBase getBtnAgregar() {
        return btnAgregar;
    }

    public BotonBase getBtnGenerar() {
        return btnGenerar;
    }

    public BotonBase getBtnEliminar() {
        return btnEliminar;
    }

    public BotonBase getBtnLimpiar() {
        return btnLimpiar;
    }

    public TablaBase getTabla() {
        return tabla;
    }

    public DefaultTableModel getModelo() {
        return modelo;
    }

    public JLabel getLblSubtotal() {
        return lblSubtotal;
    }

    public JLabel getLblIGV() {
        return lblIGV;
    }

    public JLabel getLblTotal() {
        return lblTotal;
    }
}
