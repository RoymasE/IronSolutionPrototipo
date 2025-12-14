package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Date;

public class EmpleadosVista extends FormBase {

    private JTextField txtDni, txtNombre, txtTelefono, txtCorreo, txtSueldo;
    private JSpinner spnFechaIngreso;
    private JComboBox<String> cmbArea, cmbCargo, cmbTurno;

    public EmpleadosVista(Color naranja, Color azul, Color fondo) {
        setLayout(new BorderLayout(10, 10));
        setBackground(fondo);

        // ---------- Título ----------
        JLabel titulo = new JLabel("Gestión de Empleados", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(azul);
        add(titulo, BorderLayout.NORTH);

        // ---------- Formulario ----------
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(fondo);
        form.setBorder(BorderFactory.createTitledBorder("Registrar / Editar Empleado"));

        form.add(crearCampoLargo("DNI:", txtDni = new JTextField()));
        form.add(crearCampoLargo("Nombre completo:", txtNombre = new JTextField()));
        form.add(crearCampoLargo("Teléfono:", txtTelefono = new JTextField()));
        form.add(crearCampoLargo("Correo electrónico:", txtCorreo = new JTextField()));
        form.add(crearCampoCombo("Área:", cmbArea = new JComboBox<>(new String[]{
            "Gerencia General", "Ventas", "Compras", "Finanzas", "Inventario"
        })));
        form.add(crearCampoCombo("Cargo:", cmbCargo = new JComboBox<>(new String[]{
            "Gerente General", "Gerente de Ventas", "Gerente de Compras",
            "Gerente de Finanzas", "Asesor de Ventas", "Encargado de Inventario", "Contador"
        })));
        form.add(crearCampoCombo("Turno:", cmbTurno = new JComboBox<>(new String[]{"Mañana", "Tarde"})));
        form.add(crearCampoLargo("Sueldo (S/):", txtSueldo = new JTextField()));

        spnFechaIngreso = new JSpinner(new SpinnerDateModel(new Date(), null, null, java.util.Calendar.DAY_OF_MONTH));
        spnFechaIngreso.setEditor(new JSpinner.DateEditor(spnFechaIngreso, "dd/MM/yyyy"));
        form.add(crearCampoSpinner("Fecha de ingreso:", spnFechaIngreso));

        add(form, BorderLayout.NORTH);

        // ---------- Panel central (buscador + tabla) ----------
        String[] columnas = {"ID", "DNI", "Nombre", "Área", "Cargo", "Turno", "Teléfono", "Correo", "Sueldo", "Fecha ingreso"};
        JPanel centro = crearPanelCentro(columnas, "Lista de Empleados Registrados", azul, azul, fondo);
        add(centro, BorderLayout.CENTER);

        // ---------- Panel inferior (botones) ----------
        JPanel botones = crearPanelBotones(fondo, naranja, azul, new Color(200, 50, 50));
        add(botones, BorderLayout.SOUTH);
    }

    // ---------- Métodos públicos ----------
    public void limpiarCampos() {
        txtDni.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtSueldo.setText("");
        spnFechaIngreso.setValue(new Date());
        cmbArea.setSelectedIndex(0);
        cmbCargo.setSelectedIndex(0);
        cmbTurno.setSelectedIndex(0);
    }

    // ---------- Getters ----------
    public JTextField getTxtDni() {
        return txtDni;
    }

    public JTextField getTxtNombre() {
        return txtNombre;
    }

    public JTextField getTxtTelefono() {
        return txtTelefono;
    }

    public JTextField getTxtCorreo() {
        return txtCorreo;
    }

    public JTextField getTxtSueldo() {
        return txtSueldo;
    }

    public JSpinner getSpnFechaIngreso() {
        return spnFechaIngreso;
    }

    public JComboBox<String> getCmbArea() {
        return cmbArea;
    }

    public JComboBox<String> getCmbCargo() {
        return cmbCargo;
    }

    public JComboBox<String> getCmbTurno() {
        return cmbTurno;
    }
}
