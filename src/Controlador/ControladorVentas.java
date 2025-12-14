package Controlador;

import Modelo.*;
import Vista.*;
import javax.swing.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;

public class ControladorVentas {

    private final AlmacenDatos datos;
    private final VentasVista vista;
    private Cliente clienteSeleccionado;
    private final SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");

    public ControladorVentas(AlmacenDatos datos, VentasVista vista) {
        this.datos = datos;
        this.vista = vista;

        inicializarEventos();
    }

    private void inicializarEventos() {
        // Búsqueda de cliente por DNI
        vista.getTxtDniCliente().addActionListener(e -> buscarCliente());

        // Botones
        vista.getBtnAgregar().addActionListener(e -> agregarProducto());
        vista.getBtnGenerar().addActionListener(e -> generarBoleta());
        vista.getBtnEliminar().addActionListener(e -> eliminarProductoSeleccionado());
        vista.getBtnLimpiar().addActionListener(e -> limpiarTabla());
    }

    private void buscarCliente() {
        String dni = vista.getTxtDniCliente().getText().trim();
        clienteSeleccionado = datos.buscarClientes(dni).stream()
                .filter(c -> c.getDni().equals(dni))
                .findFirst()
                .orElse(null);

        if (clienteSeleccionado != null) {
            vista.getLblNombreCliente().setText("Nombre: " + clienteSeleccionado.getNombre());
        } else {
            vista.getLblNombreCliente().setText("Cliente no encontrado");
        }
    }

    private void agregarProducto() {
        if (clienteSeleccionado == null) {
            JOptionPane.showMessageDialog(vista, "Debe ingresar un DNI válido", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String producto = (String) vista.getCmbProductos().getSelectedItem();
        int cantidad = (int) vista.getSpnCantidad().getValue();
        String metodoPago = (String) vista.getCmbPago().getSelectedItem();
        Date fecha = (Date) vista.getSpnFecha().getValue();

        if (producto.equals("Seleccione...") || metodoPago.equals("Seleccione...")) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar Producto y Método de pago", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double precioUnit = datos.getPrecioProducto(producto);
        double subtotal = precioUnit * cantidad;

        vista.getModelo().addRow(new Object[]{
                clienteSeleccionado.getNombre(),
                producto,
                cantidad,
                String.format("S/ %.2f", precioUnit),
                String.format("S/ %.2f", subtotal),
                metodoPago,
                formatoFecha.format(fecha)
        });

        // Bloquear campos después del primer producto
        vista.getTxtDniCliente().setEnabled(false);
        vista.getCmbPago().setEnabled(false);
        vista.getSpnFecha().setEnabled(false);

        actualizarResumen();
    }

    private void actualizarResumen() {
        double subtotal = 0;
        for (int i = 0; i < vista.getModelo().getRowCount(); i++) {
            String val = ((String) vista.getModelo().getValueAt(i, 4)).replace("S/ ", "").trim();
            subtotal += Double.parseDouble(val);
        }
        double igv = subtotal * 0.18;
        double total = subtotal + igv;

        vista.getLblSubtotal().setText(String.format("S/ %.2f", subtotal));
        vista.getLblIGV().setText(String.format("S/ %.2f", igv));
        vista.getLblTotal().setText(String.format("S/ %.2f", total));
    }

    private void generarBoleta() {
        if (vista.getModelo().getRowCount() == 0) {
            JOptionPane.showMessageDialog(vista, "No hay productos en la venta", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String metodoPago = (String) vista.getModelo().getValueAt(0, 5);
        String fecha = (String) vista.getModelo().getValueAt(0, 6);

        List<Object[]> productosBoleta = new ArrayList<>();
        for (int i = 0; i < vista.getModelo().getRowCount(); i++) {
            Object[] fila = new Object[]{
                    vista.getModelo().getValueAt(i, 1),
                    vista.getModelo().getValueAt(i, 2),
                    vista.getModelo().getValueAt(i, 3),
                    vista.getModelo().getValueAt(i, 4)
            };
            productosBoleta.add(fila);
        }

        double subtotal = productosBoleta.stream()
                .mapToDouble(f -> Double.parseDouble(f[3].toString().replace("S/ ", "").trim()))
                .sum();
        double igv = subtotal * 0.18;
        double total = subtotal + igv;

        new BoletaVista(clienteSeleccionado.getNombre(), fecha, metodoPago, productosBoleta, subtotal, igv, total);

        limpiarTabla();
    }

    private void eliminarProductoSeleccionado() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila != -1) {
            vista.getModelo().removeRow(fila);
            actualizarResumen();
        } else {
            JOptionPane.showMessageDialog(vista, "Seleccione un producto para eliminar", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void limpiarTabla() {
        vista.getModelo().setRowCount(0);
        vista.getLblSubtotal().setText("S/ 0.00");
        vista.getLblIGV().setText("S/ 0.00");
        vista.getLblTotal().setText("S/ 0.00");

        vista.getTxtDniCliente().setEnabled(true);
        vista.getTxtDniCliente().setText("");
        clienteSeleccionado = null;
        vista.getLblNombreCliente().setText("Nombre: ...");

        vista.getCmbProductos().setSelectedIndex(0);
        vista.getCmbPago().setSelectedIndex(0);
        vista.getCmbPago().setEnabled(true);
        vista.getSpnFecha().setEnabled(true);
        vista.getSpnFecha().setValue(new Date());
        vista.getSpnCantidad().setValue(1);
    }
}
