package Controlador;

import Modelo.*;
import Vista.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class ControladorAtencion {
    private final AlmacenDatos datos;
    private final AtencionVista vista;
    private final SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");

    public ControladorAtencion(AlmacenDatos datos, AtencionVista vista) {
        this.datos = datos;
        this.vista = vista;

        vista.setClientes(datos.getClientes());
        cargarTabla(datos.getAtenciones());

        vista.getBtnAgregar().addActionListener(e -> agregarAtencion());
        vista.getBtnEditar().addActionListener(e -> editarAtencion());
        vista.getBtnEliminar().addActionListener(e -> eliminarAtencion());
        vista.getBtnBuscar().addActionListener(e -> buscarAtencion());

        vista.getTabla().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int fila = vista.getTabla().getSelectedRow();
                    if (fila != -1) cargarCamposDesdeTabla(fila);
                }
            }
        });
    }

    private void cargarTabla(List<AtencionAlCliente> lista) {
        DefaultTableModel modelo = vista.getModelo();
        modelo.setRowCount(0);
        for (AtencionAlCliente a : lista) {
            modelo.addRow(new Object[]{
                a.getId(),
                a.getCliente().getNombre(),
                a.getTipo(),
                a.getMedio(),
                a.getEstado(),
                a.getDescripcion(),
                formatoFecha.format(a.getFecha())
            });
        }
    }

    private void agregarAtencion() {
        Cliente cliente = obtenerClienteSeleccionado();
        if (cliente == null) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar un cliente válido.");
            return;
        }

        AtencionAlCliente atencion = new AtencionAlCliente(
                0,
                cliente,
                (String) vista.getCmbTipo().getSelectedItem(),
                (String) vista.getCmbMedio().getSelectedItem(),
                (String) vista.getCmbEstado().getSelectedItem(),
                vista.getTxtDescripcion().getText(),
                (java.util.Date) vista.getSpnFecha().getValue()
        );

        datos.agregarAtencion(atencion);
        cargarTabla(datos.getAtenciones());
        limpiarCampos();
    }

    private void editarAtencion() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione una atención para editar.");
            return;
        }

        int id = (int) vista.getTabla().getValueAt(fila, 0);
        AtencionAlCliente a = datos.buscarAtencionPorId(id);
        if (a == null) return;

        Cliente cliente = obtenerClienteSeleccionado();
        if (cliente == null) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar un cliente válido.");
            return;
        }

        a.setCliente(cliente);
        a.setTipo((String) vista.getCmbTipo().getSelectedItem());
        a.setMedio((String) vista.getCmbMedio().getSelectedItem());
        a.setEstado((String) vista.getCmbEstado().getSelectedItem());
        a.setDescripcion(vista.getTxtDescripcion().getText());
        a.setFecha((java.util.Date) vista.getSpnFecha().getValue());

        cargarTabla(datos.getAtenciones());
        limpiarCampos();
    }

    private void eliminarAtencion() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione una atención para eliminar.");
            return;
        }

        int id = (int) vista.getTabla().getValueAt(fila, 0);
        AtencionAlCliente a = datos.buscarAtencionPorId(id);
        if (a != null) {
            datos.eliminarAtencion(a);
            cargarTabla(datos.getAtenciones());
            limpiarCampos();
        }
    }

    private void buscarAtencion() {
        String texto = vista.getTxtBuscar().getText().trim().toLowerCase();
        if (texto.isEmpty()) {
            cargarTabla(datos.getAtenciones());
            return;
        }

        DefaultTableModel modelo = vista.getModelo();
        modelo.setRowCount(0);

        for (AtencionAlCliente a : datos.getAtenciones()) {
            if (a.getCliente().getNombre().toLowerCase().contains(texto) ||
                a.getTipo().toLowerCase().contains(texto) ||
                a.getEstado().toLowerCase().contains(texto)) {
                modelo.addRow(new Object[]{
                    a.getId(),
                    a.getCliente().getNombre(),
                    a.getTipo(),
                    a.getMedio(),
                    a.getEstado(),
                    a.getDescripcion(),
                    formatoFecha.format(a.getFecha())
                });
            }
        }
    }

    private Cliente obtenerClienteSeleccionado() {
        String nombre = (String) vista.getCmbCliente().getSelectedItem();
        if (nombre == null) return null;
        for (Cliente c : datos.getClientes()) {
            if (c.getNombre().equals(nombre)) return c;
        }
        return null;
    }

    private void limpiarCampos() {
        if (vista.getCmbCliente().getItemCount() > 0) vista.getCmbCliente().setSelectedIndex(0);
        vista.getCmbTipo().setSelectedIndex(0);
        vista.getCmbMedio().setSelectedIndex(0);
        vista.getCmbEstado().setSelectedIndex(0);
        vista.getTxtDescripcion().setText("");
        vista.getSpnFecha().setValue(new java.util.Date());
    }

    private void cargarCamposDesdeTabla(int fila) {
        int id = (int) vista.getTabla().getValueAt(fila, 0);
        AtencionAlCliente a = datos.buscarAtencionPorId(id);
        if (a == null) return;

        vista.getCmbCliente().setSelectedItem(a.getCliente().getNombre());
        vista.getCmbTipo().setSelectedItem(a.getTipo());
        vista.getCmbMedio().setSelectedItem(a.getMedio());
        vista.getCmbEstado().setSelectedItem(a.getEstado());
        vista.getTxtDescripcion().setText(a.getDescripcion());
        vista.getSpnFecha().setValue(a.getFecha());
    }
}
