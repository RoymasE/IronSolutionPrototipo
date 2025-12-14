package Vista;

import Modelo.Cliente;
import javax.swing.*;
import java.awt.*;
import java.util.Date;
import java.util.List;

public class AtencionVista extends FormBase {

    private JComboBox<String> cmbCliente, cmbTipo, cmbMedio, cmbEstado;
    private JTextArea txtDescripcion;
    private JSpinner spnFecha;

    public AtencionVista(Color naranja, Color azul, Color fondo) {
        super();
        setBackground(fondo);
        setLayout(new BorderLayout(10, 10));

        // ----- Título -----
        JLabel titulo = new JLabel("Atención al Cliente", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(azul);
        add(titulo, BorderLayout.NORTH);

        // ----- Formulario -----
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(fondo);
        form.setBorder(BorderFactory.createTitledBorder("Registrar Reclamo / Consulta / Sugerencia"));

        // Combos
        cmbCliente = new JComboBox<>();
        cmbTipo = new JComboBox<>(new String[]{"Reclamo", "Consulta", "Sugerencia"});
        cmbMedio = new JComboBox<>(new String[]{"Presencial", "Teléfono", "WhatsApp", "Correo", "Otro"});
        cmbEstado = new JComboBox<>(new String[]{"Pendiente", "En proceso", "Resuelto"});

        form.add(crearCampoCombo("Cliente:", cmbCliente));
        form.add(crearCampoCombo("Tipo de solicitud:", cmbTipo));
        form.add(crearCampoCombo("Medio de contacto:", cmbMedio));
        form.add(crearCampoCombo("Estado de atención:", cmbEstado));

        // Descripción
        txtDescripcion = new JTextArea(4, 40);
        form.add(crearCampoDescripcion("Descripción:", txtDescripcion));

        // Fecha
        spnFecha = new JSpinner(new SpinnerDateModel());
        spnFecha.setEditor(new JSpinner.DateEditor(spnFecha, "dd/MM/yyyy"));
        form.add(crearCampoSpinner("Fecha:", spnFecha));

        add(form, BorderLayout.NORTH);

        // ----- Panel central: tabla -----
        String[] columnas = {"ID", "Cliente", "Tipo", "Medio", "Estado", "Descripción", "Fecha"};
        JPanel panelCentro = crearPanelCentro(columnas, "Lista de Solicitudes de Atención", azul, azul, fondo);
        add(panelCentro, BorderLayout.CENTER);

        // ----- Botones inferiores -----
        JPanel panelBotones = crearPanelBotones(fondo, naranja, azul, new Color(200,50,50));
        add(panelBotones, BorderLayout.SOUTH);
    }

    // ----- Setear lista de clientes -----
    public void setClientes(List<Cliente> clientes) {
        cmbCliente.removeAllItems();
        for (Cliente c : clientes) cmbCliente.addItem(c.getNombre());
    }

    // ----- Getters -----
    public JComboBox<String> getCmbCliente() { return cmbCliente; }
    public JComboBox<String> getCmbTipo() { return cmbTipo; }
    public JComboBox<String> getCmbMedio() { return cmbMedio; }
    public JComboBox<String> getCmbEstado() { return cmbEstado; }
    public JTextArea getTxtDescripcion() { return txtDescripcion; }
    public JSpinner getSpnFecha() { return spnFecha; }
}
