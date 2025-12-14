package Principal;

import javax.swing.SwingUtilities;
import Modelo.*;
import Vista.*;
import Controlador.*;
import java.awt.Color;

public class Aplicacion {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AlmacenDatos datos = new AlmacenDatos();
            VentanaPrincipal ventana = new VentanaPrincipal();

            Color naranja = new Color(255, 140, 0);
            Color azul = new Color(0, 102, 204);
            Color fondo = new Color(245, 245, 245);

            // Controladores existentes
            new ControladorInventario(datos, ventana.getInventarioVista());
            new ControladorVentas(datos, ventana.getVentasVista());

            // ✅ Controlador de Clientes
            ClientesVista clientesVista = ventana.getClientesVista();
            new ControladorClientes(datos, clientesVista);
            
            // ✅ Controlador de Empleados
            EmpleadosVista empleadosVista = ventana.getEmpleadosVista();
            new ControladorEmpleados(datos, empleadosVista);
            
            //Controlador Atencion al Cliente
            AtencionVista atencionVista = ventana.getAtencionVista();
            new ControladorAtencion(datos, atencionVista);

            ventana.setVisible(true);
        });
    }
}
