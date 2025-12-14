package Vista;

import Modelo.Cliente;
import javax.swing.*;
import java.awt.*;

public class EditarClienteDialog extends JDialog {

    private JTextField txtNombre, txtTelefono, txtCorreo, txtDireccion;
    private JButton btnGuardar, btnCancelar;
    private boolean guardado = false;

    public EditarClienteDialog(Frame parent, Cliente cliente) {
        super(parent, "Editar Cliente", true);
        setSize(400, 480);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        // Formulario con GridBagLayout
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 1;

        int y = 0;
        gbc.gridy = y++;
        form.add(crearLabelValor("ID:", String.valueOf(cliente.getId()), false), gbc);
        gbc.gridy = y++;
        form.add(crearLabelValor("DNI:", cliente.getDni(), false), gbc);

        gbc.gridy = y++;
        txtNombre = new JTextField(cliente.getNombre());
        form.add(crearLabelValor("Nombre:", txtNombre, true), gbc);
        gbc.gridy = y++;
        txtTelefono = new JTextField(cliente.getTelefono());
        form.add(crearLabelValor("Teléfono:", txtTelefono, true), gbc);
        gbc.gridy = y++;
        txtCorreo = new JTextField(cliente.getCorreo());
        form.add(crearLabelValor("Correo:", txtCorreo, true), gbc);
        gbc.gridy = y++;
        txtDireccion = new JTextField(cliente.getDireccion());
        form.add(crearLabelValor("Dirección:", txtDireccion, true), gbc);

        add(form, BorderLayout.CENTER);

        // Botones
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.setBackground(Color.WHITE);
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");
        botones.add(btnGuardar);
        botones.add(btnCancelar);
        add(botones, BorderLayout.SOUTH);

        // Acciones botones
        btnGuardar.addActionListener(e -> {
            cliente.setNombre(txtNombre.getText().trim());
            cliente.setTelefono(txtTelefono.getText().trim());
            cliente.setCorreo(txtCorreo.getText().trim());
            cliente.setDireccion(txtDireccion.getText().trim());
            guardado = true;
            dispose();
        });

        btnCancelar.addActionListener(e -> dispose());
    }

    private JPanel crearLabelValor(String label, String valor, boolean editable) {
        JTextField txt = new JTextField(valor);
        txt.setEditable(editable);
        if (!editable) {
            txt.setBackground(new Color(230, 230, 230));
        }
        txt.setPreferredSize(new Dimension(250, 35));
        return crearLabelValor(label, txt, editable);
    }

    private JPanel crearLabelValor(String label, JTextField campo, boolean editable) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Color.WHITE);

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setPreferredSize(new Dimension(100, 25));

        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panel.add(lbl, BorderLayout.WEST);
        panel.add(campo, BorderLayout.CENTER);

        return panel;
    }

    public boolean isGuardado() {
        return guardado;
    }
}
