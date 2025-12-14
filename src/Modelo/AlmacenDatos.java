package Modelo;

import java.util.*;

public class AlmacenDatos {

    // Lista principal de productos
    private List<Producto> productos = new ArrayList<>();

    // Lista principal de clientes
    private List<Cliente> clientes = new ArrayList<>();
    private int siguienteIdCliente = 1; // Para asignar IDs automáticos de clientes

    // Lista principal de empleados
    private List<Empleado> empleados = new ArrayList<>();

    // ------------------------------------------------------------
    // 🔹 Nueva lista para Atenciones al Cliente
    private List<AtencionAlCliente> atenciones = new ArrayList<>();
    private int siguienteIdAtencion = 1;

    public AlmacenDatos() {
        // 🧱 Datos iniciales de ejemplo (productos)
        productos.add(new Producto(1, "P001", "Cemento 50kg", 30, 23.50, "Ferremax S.A."));
        productos.add(new Producto(2, "P002", "Lima de mano", 15, 8.20, "Distribuidora Andina"));
        productos.add(new Producto(3, "P003", "Taladro 500W", 7, 120.00, "Materiales del Norte"));
        productos.add(new Producto(4, "P004", "Tornillo 1/4\"", 300, 0.10, "Tornillos Perú"));

        // 🧱 Datos iniciales de ejemplo para clientes
        clientes.add(new Cliente(siguienteIdCliente++, "12345678", "Juan Pérez", "987654321", "juan@mail.com", "Av. Siempre Viva 123"));
        clientes.add(new Cliente(siguienteIdCliente++, "87654321", "María López", "912345678", "maria@mail.com", "Calle Falsa 456"));
        
        // 🧱 Datos iniciales de empleados
        empleados.add(new Empleado("11111111", "Carlos Gómez", "987111222", "carlos@mail.com",
                "Ventas", "Asesor de Ventas", "Mañana", 1500, "01/01/2023"));
        empleados.add(new Empleado("22222222", "Ana Torres", "987333444", "ana@mail.com",
                "Inventario", "Encargado de Inventario", "Tarde", 1800, "15/02/2023"));

        // 🧱 Datos de ejemplo de Atenciones al Cliente
        atenciones.add(new AtencionAlCliente(siguienteIdAtencion++, clientes.get(0), "Reclamo", "Teléfono", "Pendiente", "Producto llegó dañado", new Date()));
        atenciones.add(new AtencionAlCliente(siguienteIdAtencion++, clientes.get(1), "Consulta", "WhatsApp", "En proceso", "Consulta sobre disponibilidad de cemento", new Date()));
        atenciones.add(new AtencionAlCliente(siguienteIdAtencion++, clientes.get(0), "Sugerencia", "Correo", "Resuelto", "Sugiere ampliar horario de atención", new Date()));
    }

    // ------------------------------------------------------------
    // 🔹 Métodos de productos
    // ------------------------------------------------------------
    public List<Producto> getProductos() { return productos; }
    public void agregarProducto(Producto p) { productos.add(p); }
    public void eliminarProducto(Producto p) { productos.remove(p); }
    public Producto buscarPorId(int id) {
        for (Producto p : productos) if (p.getId() == id) return p;
        return null;
    }
    public Producto buscarPorNombre(String nombre) {
        for (Producto p : productos) if (p.getNombre().equalsIgnoreCase(nombre)) return p;
        return null;
    }
    public double getPrecioProducto(String nombre) {
        for (Producto p : productos) if (p.getNombre().equalsIgnoreCase(nombre)) return p.getPrecio();
        return 0.0;
    }
    public List<String> getProveedoresUnicos() {
        Set<String> proveedores = new HashSet<>();
        for (Producto p : productos) proveedores.add(p.getProveedor());
        return new ArrayList<>(proveedores);
    }

    // ------------------------------------------------------------
    // 🔹 Métodos de clientes
    // ------------------------------------------------------------
    public List<Cliente> getClientes() { return clientes; }
    public void agregarCliente(String dni, String nombre, String telefono, String correo, String direccion) {
        Cliente c = new Cliente(siguienteIdCliente++, dni, nombre, telefono, correo, direccion);
        clientes.add(c);
    }
    public void eliminarCliente(Cliente c) { clientes.remove(c); }
    public Cliente buscarClientePorId(int id) {
        for (Cliente c : clientes) if (c.getId() == id) return c;
        return null;
    }
    public List<Cliente> buscarClientes(String texto) {
        texto = texto.toLowerCase();
        List<Cliente> resultados = new ArrayList<>();
        for (Cliente c : clientes)
            if (c.getNombre().toLowerCase().contains(texto) || c.getDni().toLowerCase().contains(texto))
                resultados.add(c);
        return resultados;
    }

    // ------------------------------------------------------------
    // 🔹 Métodos de empleados
    // ------------------------------------------------------------
    public List<Empleado> getEmpleados() { return empleados; }
    public void agregarEmpleado(Empleado e) { empleados.add(e); }
    public void eliminarEmpleado(Empleado e) { empleados.remove(e); }
    public Empleado buscarEmpleadoPorId(int id) {
        for (Empleado e : empleados) if (e.getId() == id) return e;
        return null;
    }

    // ------------------------------------------------------------
    // 🔹 Métodos de Atenciones al Cliente
    // ------------------------------------------------------------
    public List<AtencionAlCliente> getAtenciones() { return atenciones; }

    public void agregarAtencion(AtencionAlCliente a) {
        a.setId(siguienteIdAtencion++);
        atenciones.add(a);
    }

    public void eliminarAtencion(AtencionAlCliente a) { atenciones.remove(a); }

    public AtencionAlCliente buscarAtencionPorId(int id) {
        for (AtencionAlCliente a : atenciones)
            if (a.getId() == id) return a;
        return null;
    }
}
