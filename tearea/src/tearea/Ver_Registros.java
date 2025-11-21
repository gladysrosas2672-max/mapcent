package tearea;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class Ver_Registros extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable table;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Ver_Registros frame = new Ver_Registros();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Ver_Registros() {
        setTitle("Ver Registros");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 400);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setBackground(new Color(240, 245, 250)); 
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitulo = new JLabel("Registros de Administradores", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI Semibold", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(25, 50, 100));
        lblTitulo.setBounds(100, 10, 400, 30);
        contentPane.add(lblTitulo);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 50, 550, 250);
        contentPane.add(scrollPane);

        table = new JTable();
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        scrollPane.setViewportView(table);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBackground(new Color(32, 178, 170));
        btnActualizar.setForeground(Color.WHITE);
        btnActualizar.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnActualizar.setBounds(150, 320, 120, 35);
        contentPane.add(btnActualizar);
        btnActualizar.addActionListener(e -> cargarRegistros());

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBackground(new Color(220, 20, 60));
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnCerrar.setBounds(320, 320, 120, 35);
        contentPane.add(btnCerrar);
        btnCerrar.addActionListener(e -> dispose());

        
        cargarRegistros();
    }

    private void cargarRegistros() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Correo");
        modelo.addColumn("Contraseña");
        modelo.addColumn("Teléfono");

        String url = "jdbc:mysql://localhost:3306/tarea";
        String usuario = "root";
        String contraseña = "1258";
        String sql = "SELECT * FROM registro_admin";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
             Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Object[] fila = new Object[5];
                fila[0] = rs.getInt("id");
                fila[1] = rs.getString("nombre");
                fila[2] = rs.getString("correo");
                fila[3] = rs.getString("contraseña1");
                fila[4] = rs.getString("telefono");
                modelo.addRow(fila);
            }

            table.setModel(modelo);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar registros: " + e.getMessage());
        }
    }
}
