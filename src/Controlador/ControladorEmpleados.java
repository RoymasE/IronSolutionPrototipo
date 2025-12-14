package Controlador;

import Modelo.*;
import Vista.EmpleadosVista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ControladorEmpleados {

    private final AlmacenDatos datos;
    private final EmpleadosVista vista;
    private final SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");

    private boolean editando = false;
    private Empleado empleadoActual = null;

    public ControladorEmpleados(AlmacenDatos datos, EmpleadosVista vista) {
        this.datos = datos;
        this.vista = vista;
        cargarTabla();
        initController();
    }

    private void initController() {
        vista.getBtnAgregar().addActionListener(e -> agregarEmpleado());
        vista.getBtnEditar().addActionListener(e -> editarEmpleado());
        vista.getBtnEliminar().addActionListener(e -> eliminarEmpleado());
    }

    private void agregarEmpleado() {
        try {
            Empleado e = new Empleado(
                    vista.getTxtDni().getText(),
                    vista.getTxtNombre().getText(),
                    vista.getTxtTelefono().getText(),
                    vista.getTxtCorreo().getText(),
                    (String) vista.getCmbArea().getSelectedItem(),
                    (String) vista.getCmbCargo().getSelectedItem(),
                    (String) vista.getCmbTurno().getSelectedItem(),
                    Double.parseDouble(vista.getTxtSueldo().getText()),
                    formatoFecha.format(vista.getSpnFechaIngreso().getValue())
            );

            datos.agregarEmpleado(e);
            JOptionPane.showMessageDialog(null, "Empleado agregado correctamente.");
            limpiarCampos();
            cargarTabla();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al agregar empleado: " + ex.getMessage());
        }
    }

    private void editarEmpleado() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Seleccione un empleado de la tabla.");
            return;
        }

        if (!editando) {
            // Cargar datos al formulario para edición
            int id = (int) vista.getModelo().getValueAt(fila, 0);
            empleadoActual = datos.buscarEmpleadoPorId(id);
            if (empleadoActual != null) {
                vista.getTxtDni().setText(empleadoActual.getDni());
                vista.getTxtNombre().setText(empleadoActual.getNombre());
                vista.getCmbArea().setSelectedItem(empleadoActual.getArea());
                vista.getCmbCargo().setSelectedItem(empleadoActual.getCargo());
                vista.getCmbTurno().setSelectedItem(empleadoActual.getTurno());
                vista.getTxtTelefono().setText(empleadoActual.getTelefono());
                vista.getTxtCorreo().setText(empleadoActual.getCorreo());
                vista.getTxtSueldo().setText(String.valueOf(empleadoActual.getSueldo()));

                try {
                    Date fecha = formatoFecha.parse(empleadoActual.getFechaIngreso());
                    vista.getSpnFechaIngreso().setValue(fecha);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                vista.getTxtDni().setEditable(false);
                editando = true;

                JOptionPane.showMessageDialog(null, "Edite los campos y presione EDITAR de nuevo para guardar.");
            }

        } else {
            // Guardar cambios
            int opcion = JOptionPane.showConfirmDialog(
                    null,
                    "¿Está seguro de guardar los cambios de este empleado?",
                    "Confirmar edición",
                    JOptionPane.YES_NO_OPTION
            );

            if (opcion == JOptionPane.YES_OPTION && empleadoActual != null) {
                empleadoActual.setNombre(vista.getTxtNombre().getText());
                empleadoActual.setArea((String) vista.getCmbArea().getSelectedItem());
                empleadoActual.setCargo((String) vista.getCmbCargo().getSelectedItem());
                empleadoActual.setTurno((String) vista.getCmbTurno().getSelectedItem());
                empleadoActual.setTelefono(vista.getTxtTelefono().getText());
                empleadoActual.setCorreo(vista.getTxtCorreo().getText());
                empleadoActual.setSueldo(Double.parseDouble(vista.getTxtSueldo().getText()));
                empleadoActual.setFechaIngreso(formatoFecha.format(vista.getSpnFechaIngreso().getValue()));

                JOptionPane.showMessageDialog(null, "Empleado editado correctamente.");
                limpiarCampos();
                cargarTabla();
            }
            editando = false;
            empleadoActual = null;
        }
    }

    private void eliminarEmpleado() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Seleccione un empleado de la tabla.");
            return;
        }

        int id = (int) vista.getModelo().getValueAt(fila, 0);
        Empleado e = datos.buscarEmpleadoPorId(id);
        if (e != null) {
            datos.eliminarEmpleado(e);
            JOptionPane.showMessageDialog(null, "Empleado eliminado correctamente.");
            limpiarCampos();
            cargarTabla();
        }
    }

    private void cargarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) vista.getTabla().getModel();
        modelo.setRowCount(0);
        for (Empleado e : datos.getEmpleados()) {
            modelo.addRow(new Object[]{
                    e.getId(), e.getDni(), e.getNombre(), e.getArea(), e.getCargo(),
                    e.getTurno(), e.getTelefono(), e.getCorreo(), e.getSueldo(), e.getFechaIngreso()
            });
        }
    }

    private void limpiarCampos() {
        vista.getTxtDni().setText("");
        vista.getTxtDni().setEditable(true);
        vista.getTxtNombre().setText("");
        vista.getTxtTelefono().setText("");
        vista.getTxtCorreo().setText("");
        vista.getTxtSueldo().setText("");
        vista.getSpnFechaIngreso().setValue(new Date());
        vista.getCmbArea().setSelectedIndex(0);
        vista.getCmbCargo().setSelectedIndex(0);
        vista.getCmbTurno().setSelectedIndex(0);
        vista.getTxtBuscar().setText("");
        vista.getTabla().clearSelection();

        editando = false;
        empleadoActual = null;
    }
}
