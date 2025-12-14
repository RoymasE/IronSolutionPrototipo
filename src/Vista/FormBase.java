package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Clase base para formularios con campos, combos, spinners, botones, tabla, fecha y descripción.
 */
public abstract class FormBase extends JPanel {

    // ----- Campos y componentes básicos -----
    protected JTextField txtBuscar;
    protected BotonBase btnAgregar, btnEditar, btnEliminar, btnBuscar, btnLimpiar;
    protected TablaBase tabla;
    protected DefaultTableModel modelo;

    // Constructor
    public FormBase() {
        setLayout(new BorderLayout(10, 10));
    }

    // ----------------- MÉTODOS PARA CAMPOS -----------------
    protected JPanel crearCampoLargo(String etiqueta, JTextField campo) {
        JPanel panel = new JPanel(new BorderLayout(10,5));
        panel.setBackground(new Color(250,250,250));
        panel.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));

        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setPreferredSize(new Dimension(200,25));

        campo.setPreferredSize(new Dimension(400,28));
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setBorder(BorderFactory.createLineBorder(new Color(210,210,210)));

        panel.add(lbl, BorderLayout.WEST);
        panel.add(campo, BorderLayout.CENTER);
        return panel;
    }

    protected JPanel crearCampoCombo(String etiqueta, JComboBox<String> combo) {
        JPanel panel = new JPanel(new BorderLayout(10,5));
        panel.setBackground(new Color(250,250,250));
        panel.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));

        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setPreferredSize(new Dimension(200,25));

        combo.setPreferredSize(new Dimension(400,28));
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setBorder(BorderFactory.createLineBorder(new Color(210,210,210)));

        panel.add(lbl, BorderLayout.WEST);
        panel.add(combo, BorderLayout.CENTER);
        return panel;
    }

    protected JPanel crearCampoSpinner(String etiqueta, JSpinner spinner) {
        JPanel panel = new JPanel(new BorderLayout(10,5));
        panel.setBackground(new Color(250,250,250));
        panel.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));

        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setPreferredSize(new Dimension(200,25));

        spinner.setPreferredSize(new Dimension(400,28));

        panel.add(lbl, BorderLayout.WEST);
        panel.add(spinner, BorderLayout.CENTER);
        return panel;
    }

    protected JPanel crearCampoFecha(String etiqueta, JSpinner spinner) {
        spinner = new JSpinner(new SpinnerDateModel());
        spinner.setEditor(new JSpinner.DateEditor(spinner, "dd/MM/yyyy"));
        return crearCampoSpinner(etiqueta, spinner);
    }

    protected JPanel crearCampoDescripcion(String etiqueta, JTextArea area) {
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Segoe UI", Font.PLAIN,13));
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(400,80));

        JPanel panel = new JPanel(new BorderLayout(10,5));
        panel.setBackground(new Color(250,250,250));
        panel.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));

        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.BOLD,13));
        lbl.setPreferredSize(new Dimension(200,25));

        panel.add(lbl, BorderLayout.WEST);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    // ----------------- PANEL DE BOTONES -----------------
    protected JPanel crearPanelBotones(Color fondo, Color colorAgregar, Color colorEditar, Color colorEliminar) {
        JPanel botones = new JPanel(new FlowLayout());
        botones.setBackground(fondo);

        btnAgregar = new BotonBase("Agregar", colorAgregar, Color.WHITE);
        btnEditar = new BotonBase("Editar", colorEditar, Color.WHITE);
        btnEliminar = new BotonBase("Eliminar", colorEliminar, Color.WHITE);
        btnLimpiar = new BotonBase("Limpiar", Color.GRAY, Color.WHITE);

        botones.add(btnAgregar);
        botones.add(btnEditar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        return botones;
    }

    // ----------------- PANEL CENTRAL CON BUSQUEDA + TABLA -----------------
    protected JPanel crearPanelCentro(String[] columnas, String tituloTabla, Color colorHeader, Color colorBuscar, Color fondo) {
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBusqueda.setBackground(fondo);

        btnBuscar = new BotonBase("Buscar", colorBuscar, Color.WHITE);

        txtBuscar = new JTextField();
        // 🔹 Ajuste de altura igual a la del botón "Buscar"
        Dimension dim = btnBuscar.getPreferredSize();
        txtBuscar.setPreferredSize(new Dimension(200, dim.height));
        txtBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        panelBusqueda.add(new JLabel("Buscar:"));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);

        // Tabla
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tabla = new TablaBase(modelo, colorHeader);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder(tituloTabla));

        JPanel centro = new JPanel(new BorderLayout());
        centro.add(panelBusqueda, BorderLayout.NORTH);
        centro.add(scroll, BorderLayout.CENTER);

        return centro;
    }

    // ----------------- GETTERS -----------------
    public BotonBase getBtnAgregar() { return btnAgregar; }
    public BotonBase getBtnEditar() { return btnEditar; }
    public BotonBase getBtnEliminar() { return btnEliminar; }
    public BotonBase getBtnLimpiar() { return btnLimpiar; }
    public BotonBase getBtnBuscar() { return btnBuscar; }
    public JTextField getTxtBuscar() { return txtBuscar; }
    public JTable getTabla() { return tabla; }
    public DefaultTableModel getModelo() { return modelo; }
}
