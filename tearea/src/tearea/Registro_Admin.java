package tearea;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.sql.*;
import java.awt.Color;

public class Registro_Admin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Registro_Admin frame = new Registro_Admin();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public Registro_Admin() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(240, 245, 250)); 
		panel.setBounds(0, 0, 484, 461);
		contentPane.add(panel);
		panel.setLayout(null);

		JLabel lblTitulo = new JLabel("Registro de Admin", SwingConstants.CENTER);
		lblTitulo.setForeground(new Color(25, 50, 100));
		lblTitulo.setFont(new Font("Segoe UI Semibold", Font.BOLD, 24));
		lblTitulo.setBounds(88, 30, 300, 40);
		panel.add(lblTitulo);

		
		Font labelFont = new Font("Segoe UI", Font.ITALIC, 15);
		Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
		Color labelColor = new Color(40, 40, 40);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setForeground(labelColor);
		lblNombre.setFont(labelFont);
		lblNombre.setBounds(58, 90, 100, 25);
		panel.add(lblNombre);

		textField = new JTextField();
		textField.setFont(fieldFont);
		textField.setBounds(168, 90, 250, 25);
		panel.add(textField);

		JLabel lblCorreo = new JLabel("Correo:");
		lblCorreo.setForeground(labelColor);
		lblCorreo.setFont(labelFont);
		lblCorreo.setBounds(58, 130, 100, 25);
		panel.add(lblCorreo);

		textField_1 = new JTextField();
		textField_1.setFont(fieldFont);
		textField_1.setBounds(168, 130, 250, 25);
		panel.add(textField_1);

		JLabel lblContraseña = new JLabel("Contraseña:");
		lblContraseña.setForeground(labelColor);
		lblContraseña.setFont(labelFont);
		lblContraseña.setBounds(58, 170, 100, 25);
		panel.add(lblContraseña);

		textField_2 = new JTextField();
		textField_2.setFont(fieldFont);
		textField_2.setBounds(168, 170, 250, 25);
		panel.add(textField_2);

		JLabel lblTelefono = new JLabel("Teléfono:");
		lblTelefono.setForeground(labelColor);
		lblTelefono.setFont(labelFont);
		lblTelefono.setBounds(58, 210, 100, 25);
		panel.add(lblTelefono);

		textField_3 = new JTextField();
		textField_3.setFont(fieldFont);
		textField_3.setBounds(168, 210, 250, 25);
		panel.add(textField_3);

		
		JButton btnInicio = new JButton("Inicio");
		btnInicio.setBackground(new Color(70, 130, 180));
		btnInicio.setForeground(Color.WHITE);
		btnInicio.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnInicio.setBounds(58, 300, 150, 45);
		panel.add(btnInicio);
		btnInicio.addActionListener(e -> {
			Principal guardadosFrame = new Principal();
			guardadosFrame.setVisible(true);
			dispose();
		});

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setBackground(new Color(32, 178, 170));
		btnGuardar.setForeground(Color.WHITE);
		btnGuardar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnGuardar.setBounds(268, 300, 150, 45);
		panel.add(btnGuardar);
		btnGuardar.addActionListener(e -> {
			String nombre = textField.getText();
			String correo = textField_1.getText();
			String contraseña1 = textField_2.getText();
			String telefono = textField_3.getText();

			if (nombre.isEmpty() || correo.isEmpty() || contraseña1.isEmpty() || telefono.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Por favor completa todos los campos.");
			} else {
				guardarRegistroAdmin(nombre, correo, contraseña1, telefono);
			}
		});
	}

	private void guardarRegistroAdmin(String nombre, String correo, String contraseña1, String telefono) {
		String url = "jdbc:mysql://localhost:3306/tarea";
		String usuario = "root";
		String contraseña = "1258";

		String sql = "INSERT INTO registro_admin (nombre, correo, contraseña1, telefono) VALUES (?, ?, ?, ?)";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
			PreparedStatement ps = conexion.prepareStatement(sql);
			ps.setString(1, nombre);
			ps.setString(2, correo);
			ps.setString(3, contraseña1);
			ps.setString(4, telefono);

			ps.executeUpdate();
			ps.close();
			conexion.close();

			JOptionPane.showMessageDialog(null, "Administrador guardado correctamente.");
		} catch (ClassNotFoundException | SQLException e) {
			JOptionPane.showMessageDialog(null, "Error al guardar: " + e.getMessage());
		}
	}
}
