package Vista;

import Modelo.Cliente;
import javax.swing.*;
import java.awt.*;

public class ClientesVista extends FormBase {

    private JTextField txtDni, txtNombre, txtTelefono, txtCorreo, txtDireccion;

    public ClientesVista(Color naranja, Color azul, Color fondo) {
        setLayout(new BorderLayout(10, 10));
        setBackground(fondo);

        // Título
        JLabel titulo = new JLabel("Gestión de Clientes", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(azul);
        add(titulo, BorderLayout.NORTH);

        // Formulario
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(fondo);
        form.setBorder(BorderFactory.createTitledBorder("Registrar / Editar Cliente"));

        form.add(crearCampoLargo("DNI:", txtDni = new JTextField()));
        form.add(crearCampoLargo("Nombre completo:", txtNombre = new JTextField()));
        form.add(crearCampoLargo("Teléfono:", txtTelefono = new JTextField()));
        form.add(crearCampoLargo("Correo electrónico:", txtCorreo = new JTextField()));
        form.add(crearCampoLargo("Dirección:", txtDireccion = new JTextField()));

        add(form, BorderLayout.NORTH);

        // Panel central: buscador + tabla
        String[] columnas = {"ID", "DNI", "Nombre", "Teléfono", "Correo", "Dirección"};
        JPanel centro = crearPanelCentro(columnas, "Lista de Clientes", azul, azul, fondo);
        add(centro, BorderLayout.CENTER);

        // Panel inferior: botones
        JPanel botones = crearPanelBotones(fondo, naranja, azul, new Color(200, 50, 50));
        add(botones, BorderLayout.SOUTH);
    }

    // Limpiar campos del formulario
    public void limpiarCampos() {
        txtDni.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
    }

    // Getters
    public JTextField getTxtDni() { return txtDni; }
    public JTextField getTxtNombre() { return txtNombre; }
    public JTextField getTxtTelefono() { return txtTelefono; }
    public JTextField getTxtCorreo() { return txtCorreo; }
    public JTextField getTxtDireccion() { return txtDireccion; }
}
