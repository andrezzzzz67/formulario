import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.sql.Statement;

public class formularioClientes extends JFrame {

    JTextField txtNombre;
    JTextField txtTelefono;
    JTextField txtCorreo;
    JTextField txtBuscar;

    Connection cn;

    public formularioClientes() {

        cn = conexion.conectar();

        setTitle("Registro de Clientes");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(8,2));

        add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        add(txtNombre);

        add(new JLabel("Telefono:"));
        txtTelefono = new JTextField();
        add(txtTelefono);

        add(new JLabel("Correo:"));
        txtCorreo = new JTextField();
        add(txtCorreo);

        add(new JLabel("Buscar Nombre:"));
        txtBuscar = new JTextField();
        add(txtBuscar);

        JButton btnGuardar = new JButton("Guardar");
        add(btnGuardar);
        JButton btnBuscar = new JButton("Buscar");
        add(btnBuscar);
        JButton btnEliminar = new JButton("Eliminar");
        add(btnEliminar);
        JButton btnVer = new JButton("Ver Clientes");
        add(btnVer);

        btnGuardar.addActionListener(e -> guardarCliente());
        btnBuscar.addActionListener(e -> buscarCliente());
        btnEliminar.addActionListener(e -> eliminarCliente());
        btnVer.addActionListener(e -> verClientes());

        setVisible(true);
    }
    private void verClientes() {

        try {

            StringBuilder datos = new StringBuilder();

            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(
                    "SELECT * FROM clientes");

            while (rs.next()) {

                datos.append("ID: ")
                        .append(rs.getInt("id"))
                        .append(" | Nombre: ")
                        .append(rs.getString("nombre"))
                        .append(" | Telefono: ")
                        .append(rs.getString("telefono"))
                        .append(" | Correo: ")
                        .append(rs.getString("correo"))
                        .append("\n");

            }

            JOptionPane.showMessageDialog(
                    this,
                    datos.toString()
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );

        }
    }

    private void guardarCliente() {

        try {

            String sql =
                    "INSERT INTO clientes(nombre, telefono, correo) VALUES(?,?,?)";

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setString(1, txtNombre.getText());
            ps.setString(2, txtTelefono.getText());
            ps.setString(3, txtCorreo.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Cliente guardado correctamente");

            txtNombre.setText("");
            txtTelefono.setText("");
            txtCorreo.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());

        }
    }
    private void buscarCliente() {

        try {

            String nombre = txtBuscar.getText();

            PreparedStatement ps = cn.prepareStatement(
                    "SELECT * FROM clientes WHERE nombre LIKE ?");

            ps.setString(1, "%" + nombre + "%");

            ResultSet rs = ps.executeQuery();

            String resultado = "";

            while (rs.next()) {

                resultado += "Nombre: "
                        + rs.getString("nombre")
                        + "\nTelefono: "
                        + rs.getString("telefono")
                        + "\nCorreo: "
                        + rs.getString("correo")
                        + "\n\n";
            }

            if (resultado.equals("")) {
                resultado = "No se encontraron clientes";
            }

            JOptionPane.showMessageDialog(this, resultado);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }
    private void eliminarCliente() {

        try {

            String nombre = txtBuscar.getText();

            PreparedStatement ps = cn.prepareStatement(
                    "DELETE FROM clientes WHERE nombre = ?");

            ps.setString(1, nombre);

            int filas = ps.executeUpdate();

            if (filas > 0) {

                JOptionPane.showMessageDialog(this,
                        "Cliente eliminado.");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Cliente no encontrado.");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());

        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new formularioClientes();
        });
    }
}