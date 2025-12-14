package Vista;

import Controlador.ControladorCompras;
import Modelo.AlmacenDatos;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private JTabbedPane pestañas;
    private InventarioVista inventarioVista;
    private VentasVista ventasVista;
    private ComprasVista comprasVista;
    private ClientesVista clientesVista;
    private EmpleadosVista empleadosVista;
    private ReportesVista reportesVista;
    private AtencionVista atencionVista;

    public VentanaPrincipal() {
        setTitle("Ferretería IronSolutions - Sistema de Gestión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Colores principales
        Color naranja = new Color(245, 124, 0);
        Color azulOscuro = new Color(10, 44, 107);
        Color fondo = new Color(250, 250, 250);

        // Cabecera
        JPanel cabecera = new JPanel(new BorderLayout());
        cabecera.setBackground(azulOscuro);

        JLabel lblTitulo = new JLabel("Ferretería IronSolutions");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        cabecera.add(lblTitulo, BorderLayout.WEST);

        JLabel lblSub = new JLabel("Sistema de Gestión Empresarial - 2025", SwingConstants.RIGHT);
        lblSub.setForeground(Color.WHITE);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cabecera.add(lblSub, BorderLayout.EAST);

        cabecera.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(cabecera, BorderLayout.NORTH);

        // Pestañas
        pestañas = new JTabbedPane();
        pestañas.setFont(new Font("Segoe UI", Font.BOLD, 14));
        pestañas.setBackground(fondo);
        pestañas.setForeground(azulOscuro);

        // Panel de inicio
        JPanel inicio = crearPanelInicio(fondo, azulOscuro);

        // Inicializamos vistas
        inventarioVista = new InventarioVista(naranja, azulOscuro, fondo);
        ventasVista = new VentasVista(naranja, azulOscuro, fondo);
        comprasVista = new ComprasVista(naranja, azulOscuro, fondo);
        clientesVista = new ClientesVista(naranja, azulOscuro, fondo);
        empleadosVista = new EmpleadosVista(naranja, azulOscuro, fondo);
        reportesVista = new ReportesVista(naranja, azulOscuro, fondo);
        atencionVista = new AtencionVista(naranja, azulOscuro, fondo);

        // Crear almacén de datos y controlador de compras
        AlmacenDatos datos = new AlmacenDatos();
        new ControladorCompras(datos, comprasVista);

        // Agregar pestañas
        pestañas.addTab("Inicio", inicio);
        pestañas.addTab("Ventas", ventasVista);
        pestañas.addTab("Compras", comprasVista);
        pestañas.addTab("Inventario", inventarioVista);
        pestañas.addTab("Clientes", clientesVista);
        pestañas.addTab("Empleados", empleadosVista);
        pestañas.addTab("Reportes", reportesVista);
        pestañas.addTab("Atención", atencionVista);

        add(pestañas, BorderLayout.CENTER);
    }

    private JPanel crearPanelInicio(Color fondo, Color azulOscuro) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(fondo);

        JLabel lbl = new JLabel("<html><center>"
                + "<h2 style='color:#0A2C6B;'>Bienvenido al Sistema de Gestión</h2>"
                + "<h3 style='color:#0A2C6B;'>Ferretería IronSolutions</h3>"
                + "<p>Gestione de manera eficiente ventas, compras, inventario y atención de clientes.</p>"
                + "</center></html>", SwingConstants.CENTER);

        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        panel.add(lbl, BorderLayout.CENTER);
        return panel;
    }

    // Getters de las vistas
    public InventarioVista getInventarioVista() {
        return inventarioVista;
    }

    public VentasVista getVentasVista() {
        return ventasVista;
    }

    public ComprasVista getComprasVista() {
        return comprasVista;
    }

    public ClientesVista getClientesVista() {
        return clientesVista;
    }

    public EmpleadosVista getEmpleadosVista() {
        return empleadosVista;
    }

    public ReportesVista getReportesVista() {
        return reportesVista;
    }

    public AtencionVista getAtencionVista() {
        return atencionVista;
    }
}
