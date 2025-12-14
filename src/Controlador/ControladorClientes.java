package Controlador;

import Modelo.*;
import Vista.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ControladorClientes {

    private final ClientesVista vista;
    private final AlmacenDatos datos;

    public ControladorClientes(AlmacenDatos datos, ClientesVista vista) {
        this.datos = datos;
        this.vista = vista;

        vista.getBtnAgregar().addActionListener(e -> agregarCliente());
        vista.getBtnEditar().addActionListener(e -> editarCliente());
        vista.getBtnEliminar().addActionListener(e -> eliminarCliente());
        vista.getBtnBuscar().addActionListener(e -> buscarCliente());

        actualizarTabla();
    }

    private void agregarCliente() {
        String dni = vista.getTxtDni().getText().trim();
        String nombre = vista.getTxtNombre().getText().trim();
        String telefono = vista.getTxtTelefono().getText().trim();
        String correo = vista.getTxtCorreo().getText().trim();
        String direccion = vista.getTxtDireccion().getText().trim();

        if (dni.isEmpty() || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "DNI y Nombre son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        datos.agregarCliente(dni, nombre, telefono, correo, direccion);
        vista.limpiarCampos();
        actualizarTabla();
    }

    private void editarCliente() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un cliente para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) vista.getModelo().getValueAt(fila, 0);
        Cliente c = datos.buscarClientePorId(id);
        if (c != null) {
            EditarClienteDialog dialog = new EditarClienteDialog((Frame) SwingUtilities.getWindowAncestor(vista), c);
            dialog.setVisible(true);

            if (dialog.isGuardado()) {
                actualizarTabla();
            }
        }
    }

    private void eliminarCliente() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un cliente para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) vista.getModelo().getValueAt(fila, 0);
        Cliente c = datos.buscarClientePorId(id);
        if (c != null) {
            int confirm = JOptionPane.showConfirmDialog(vista,
                    "¿Está seguro de eliminar al cliente \"" + c.getNombre() + "\"?",
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                datos.eliminarCliente(c);
                actualizarTabla();
            }
        }
    }

    private void buscarCliente() {
        String texto = vista.getTxtBuscar().getText().trim();
        List<Cliente> resultados = datos.buscarClientes(texto);

        DefaultTableModel modelo = vista.getModelo();
        modelo.setRowCount(0);

        for (Cliente c : resultados) {
            modelo.addRow(new Object[]{
                    c.getId(),
                    c.getDni(),
                    c.getNombre(),
                    c.getTelefono(),
                    c.getCorreo(),
                    c.getDireccion()
            });
        }
    }

    private void actualizarTabla() {
        DefaultTableModel modelo = vista.getModelo();
        modelo.setRowCount(0);
        for (Cliente c : datos.getClientes()) {
            modelo.addRow(new Object[]{
                    c.getId(),
                    c.getDni(),
                    c.getNombre(),
                    c.getTelefono(),
                    c.getCorreo(),
                    c.getDireccion()
            });
        }
    }
}
