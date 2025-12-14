package Controlador;

import Modelo.*;
import Vista.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;

public class ControladorCompras {

    private final AlmacenDatos datos;
    private final ComprasVista vista;
    private final List<Producto> productosCompra = new ArrayList<>();

    public ControladorCompras(AlmacenDatos datos, ComprasVista vista) {
        this.datos = datos;
        this.vista = vista;
        inicializarEventos();
        cargarProductosEnCombo();
        cargarProveedoresEnCombo();
    }

    // -------------------- Combos dinámicos --------------------
    private void cargarProductosEnCombo() {
        JComboBox<String> combo = vista.getCmbProducto();
        combo.removeAllItems();
        combo.addItem("Seleccione...");
        for (Producto p : datos.getProductos()) {
            combo.addItem(p.getNombre());
        }
    }

    private void cargarProveedoresEnCombo() {
        JComboBox<String> combo = vista.getCmbProveedor();
        combo.removeAllItems();
        combo.addItem("Seleccione proveedor...");

        List<String> proveedores = new ArrayList<>();
        for (Producto p : datos.getProductos()) {
            if (!proveedores.contains(p.getProveedor())) {
                proveedores.add(p.getProveedor());
            }
        }
        for (String prov : proveedores) {
            combo.addItem(prov);
        }
    }

    // -------------------- Inicializar eventos --------------------
    private void inicializarEventos() {
        vista.getBtnAgregar().addActionListener(e -> agregarProductoCompra());
        vista.getBtnRegistrarCompra().addActionListener(e -> registrarCompra());
        vista.getBtnEliminarProducto().addActionListener(e -> eliminarProducto());
        vista.getBtnLimpiarTodo().addActionListener(e -> limpiarTodo());

        vista.getBtnNuevoProveedor().addActionListener(e -> agregarNuevoProveedor());
        vista.getBtnNuevoProducto().addActionListener(e -> agregarNuevoProducto());
    }

    private void agregarNuevoProveedor() {
        String nuevoProveedor = JOptionPane.showInputDialog(vista, "Ingrese el nombre del nuevo proveedor:");
        if (nuevoProveedor != null && !nuevoProveedor.trim().isEmpty()) {
            vista.getCmbProveedor().addItem(nuevoProveedor.trim());
            vista.getCmbProveedor().setSelectedItem(nuevoProveedor.trim());
            JOptionPane.showMessageDialog(vista, "Proveedor agregado correctamente ✅");
        } else if (nuevoProveedor != null) {
            JOptionPane.showMessageDialog(vista, "No se ingresó ningún nombre.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void agregarNuevoProducto() {
        String nuevoProducto = JOptionPane.showInputDialog(vista, "Ingrese el nombre del nuevo producto:");
        if (nuevoProducto != null && !nuevoProducto.trim().isEmpty()) {
            vista.getCmbProducto().addItem(nuevoProducto.trim());
            vista.getCmbProducto().setSelectedItem(nuevoProducto.trim());
            JOptionPane.showMessageDialog(vista, "Producto agregado correctamente ✅");
        } else if (nuevoProducto != null) {
            JOptionPane.showMessageDialog(vista, "No se ingresó ningún nombre.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    // -------------------- CRUD Productos Compra --------------------
    private void agregarProductoCompra() {
        try {
            String proveedor = (String) vista.getCmbProveedor().getSelectedItem();
            String nombreProducto = (String) vista.getCmbProducto().getSelectedItem();
            int cantidad = (int) vista.getSpnCantidad().getValue();
            double costoUnitario = Double.parseDouble(vista.getTxtCostoUnitario().getText());

            if (proveedor.equals("Seleccione proveedor...") || nombreProducto.equals("Seleccione...")) {
                JOptionPane.showMessageDialog(vista, "Seleccione un proveedor y producto válidos.");
                return;
            }

            Producto p = new Producto(
                    datos.getProductos().size() + 1,
                    generarCodigo(nombreProducto),
                    nombreProducto,
                    cantidad,
                    costoUnitario,
                    proveedor
            );

            productosCompra.add(p);
            actualizarTablaCompra();
            vista.limpiarCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Ingrese un costo unitario válido.");
        }
    }

    private void eliminarProducto() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un producto para eliminar.");
            return;
        }
        productosCompra.remove(fila);
        actualizarTablaCompra();
    }

    private void limpiarTodo() {
        productosCompra.clear();
        vista.limpiarCampos();
        vista.limpiarTabla();
    }

    // -------------------- Registrar compra --------------------
    private void registrarCompra() {
        if (productosCompra.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "No hay productos en la compra.");
            return;
        }

        double subtotal = productosCompra.stream()
                .mapToDouble(p -> p.getPrecio() * p.getStock())
                .sum();
        double igv = subtotal * 0.18;
        double total = subtotal + igv;

        String mensaje = String.format("""
                🧾 Resumen de compra:
                Fecha: %s
                Subtotal: S/ %.2f
                IGV (18%%): S/ %.2f
                Total: S/ %.2f
                """, vista.getFechaCompra(), subtotal, igv, total);

        int confirm = JOptionPane.showConfirmDialog(vista, mensaje + "\n¿Desea registrar la compra?",
                "Confirmar", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            for (Producto nuevo : productosCompra) {
                Producto existente = datos.buscarPorNombre(nuevo.getNombre());
                if (existente != null) {
                    existente.setStock(existente.getStock() + nuevo.getStock());
                } else {
                    datos.agregarProducto(nuevo);
                }
            }
            cargarProductosEnCombo();
            cargarProveedoresEnCombo();
            JOptionPane.showMessageDialog(vista, "Compra registrada correctamente.");
            limpiarTodo();
        }
    }

    // -------------------- Actualizar tabla --------------------
    private void actualizarTablaCompra() {
        DefaultTableModel modelo = vista.getModelo();
        modelo.setRowCount(0);

        double subtotal = 0;
        for (Producto p : productosCompra) {
            double totalItem = p.getPrecio() * p.getStock();
            subtotal += totalItem;

            modelo.addRow(new Object[]{
                    p.getProveedor(),
                    p.getNombre(),
                    p.getStock(),
                    String.format("S/ %.2f", p.getPrecio()),
                    String.format("S/ %.2f", totalItem)
            });
        }

        vista.actualizarResumen(subtotal);
    }

    // -------------------- Generar código --------------------
    private String generarCodigo(String nombre) {
        return nombre.substring(0, Math.min(3, nombre.length())).toUpperCase() + "-" + (int) (Math.random() * 999);
    }
}
