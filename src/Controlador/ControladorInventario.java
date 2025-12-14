package Controlador;

import Modelo.*;
import Vista.*;
import javax.swing.*;
import java.util.List;
import java.util.stream.Collectors;

public class ControladorInventario {

    private final AlmacenDatos datos;
    private final InventarioVista vista;

    public ControladorInventario(AlmacenDatos datos, InventarioVista vista) {
        this.datos = datos;
        this.vista = vista;

        inicializarEventos();
        vista.cargarTabla(datos.getProductos());
    }

    private void inicializarEventos() {
        vista.getBtnBuscar().addActionListener(e -> buscarProductos());
        vista.getBtnEliminar().addActionListener(e -> eliminarProducto());
        vista.getBtnEditar().addActionListener(e -> editarProducto());
    }

    private void buscarProductos() {
        String texto = vista.getTxtBuscar().getText().trim().toLowerCase();
        List<Producto> filtrados;

        if (texto.isEmpty()) {
            filtrados = datos.getProductos();
        } else {
            filtrados = datos.getProductos().stream()
                    .filter(p -> p.getNombre().toLowerCase().contains(texto) ||
                                 p.getCodigo().toLowerCase().contains(texto) ||
                                 p.getProveedor().toLowerCase().contains(texto))
                    .collect(Collectors.toList());
        }

        vista.cargarTabla(filtrados);
    }

    private void eliminarProducto() {
        int id = vista.obtenerIdSeleccionado();
        if (id == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un producto para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Producto p = datos.buscarPorId(id);
        if (p != null) {
            int confirm = JOptionPane.showConfirmDialog(vista,
                    "¿Está seguro de eliminar el producto \"" + p.getNombre() + "\"?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                datos.eliminarProducto(p);
                vista.cargarTabla(datos.getProductos());
                JOptionPane.showMessageDialog(vista, "Producto eliminado correctamente.");
            }
        }
    }

    private void editarProducto() {
        int id = vista.obtenerIdSeleccionado();
        if (id == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un producto para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Producto p = datos.buscarPorId(id);
        if (p == null) return;

        JTextField txtNombre = new JTextField(p.getNombre());
        JTextField txtProveedor = new JTextField(p.getProveedor());
        JTextField txtStock = new JTextField(String.valueOf(p.getStock()));
        JTextField txtPrecio = new JTextField(String.valueOf(p.getPrecio()));

        JTextField txtId = new JTextField(String.valueOf(p.getId()));
        txtId.setEnabled(false);
        JTextField txtCodigo = new JTextField(p.getCodigo());
        txtCodigo.setEnabled(false);

        Object[] campos = {
            "ID:", txtId,
            "Código:", txtCodigo,
            "Nombre:", txtNombre,
            "Proveedor:", txtProveedor,
            "Stock:", txtStock,
            "Precio Unit. (S/):", txtPrecio
        };

        int opcion = JOptionPane.showConfirmDialog(
                vista,
                campos,
                "Editar Producto",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (opcion == JOptionPane.OK_OPTION) {
            try {
                String nombre = txtNombre.getText().trim();
                String proveedor = txtProveedor.getText().trim();
                int stock = Integer.parseInt(txtStock.getText().trim());
                double precio = Double.parseDouble(txtPrecio.getText().trim());

                if (nombre.isEmpty() || proveedor.isEmpty()) {
                    JOptionPane.showMessageDialog(vista, "Complete todos los campos obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                p.setNombre(nombre);
                p.setProveedor(proveedor);
                p.setStock(stock);
                p.setPrecio(precio);

                vista.cargarTabla(datos.getProductos());
                JOptionPane.showMessageDialog(vista, "Producto actualizado correctamente.");

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(vista, "Stock y precio deben ser valores numéricos válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
