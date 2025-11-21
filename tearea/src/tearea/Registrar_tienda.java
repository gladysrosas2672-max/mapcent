package tearea;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.awt.Color;

public class Registrar_tienda extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Registrar_tienda frame = new Registrar_tienda();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public Registrar_tienda() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 450);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(245, 245, 255)); 
		panel.setBounds(0, 0, 434, 411);
		contentPane.add(panel);
		panel.setLayout(null);

		JLabel lblTitulo = new JLabel("Registro de Tienda", SwingConstants.CENTER);
		lblTitulo.setBounds(123, 11, 187, 30);
		lblTitulo.setForeground(new Color(60, 20, 100));
		lblTitulo.setFont(new Font("Segoe UI Semibold", Font.BOLD, 22));
		panel.add(lblTitulo);

		JLabel lblNombre = new JLabel("Nombre de la Tienda:");
		lblNombre.setFont(new Font("Tahoma", Font.ITALIC, 13));
		lblNombre.setBounds(10, 80, 141, 14);
		panel.add(lblNombre);

		JLabel lblImagen = new JLabel("");
		lblImagen.setIcon(new ImageIcon("C:\\Users\\glady\\Pictures\\CENT,,,G.png"));
		lblImagen.setBounds(160, 20, 108, 95); 
		panel.add(lblImagen);

		textField = new JTextField();
		textField.setBounds(10, 98, 141, 20);
		panel.add(textField);
		textField.setColumns(10);

		JLabel lblUbicacion = new JLabel("Ubicación:");
		lblUbicacion.setFont(new Font("Tahoma", Font.ITALIC, 13));
		lblUbicacion.setBounds(10, 130, 141, 14);
		panel.add(lblUbicacion);

		textField_1 = new JTextField();
		textField_1.setBounds(10, 148, 141, 20);
		panel.add(textField_1);
		textField_1.setColumns(10);

		JLabel lblTelefono = new JLabel("Teléfono:");
		lblTelefono.setFont(new Font("Tahoma", Font.ITALIC, 13));
		lblTelefono.setBounds(10, 179, 141, 14);
		panel.add(lblTelefono);

		textField_2 = new JTextField();
		textField_2.setBounds(10, 197, 141, 20);
		panel.add(textField_2);
		textField_2.setColumns(10);

		JLabel lblHorario = new JLabel("Horario:");
		lblHorario.setFont(new Font("Tahoma", Font.ITALIC, 13));
		lblHorario.setBounds(10, 228, 141, 14);
		panel.add(lblHorario);

		textField_3 = new JTextField();
		textField_3.setBounds(10, 246, 141, 20);
		panel.add(textField_3);
		textField_3.setColumns(10);

		JButton btnInicio = new JButton("Inicio");
		btnInicio.setBackground(new Color(70, 130, 180));
		btnInicio.setForeground(Color.WHITE);
		btnInicio.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnInicio.setBounds(10, 310, 169, 55);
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
		btnGuardar.setBounds(255, 308, 169, 55);
		panel.add(btnGuardar);

		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombre_tienda = textField.getText();
				String ubicacion = textField_1.getText();
				String telefono = textField_2.getText();
				String horario = textField_3.getText();

				if (nombre_tienda.isEmpty() || ubicacion.isEmpty() || telefono.isEmpty() || horario.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Por favor completa todos los campos.");
				} else {
					guardarRegistroT(nombre_tienda, ubicacion, telefono, horario);
				}
			}

			private void guardarRegistroT(String nombre_tienda, String ubicacion, String telefono, String horario) {
				String url = "jdbc:mysql://localhost:3306/tarea";
				String usuario = "root";
				String contraseña = "1258";

				String sql = "INSERT INTO registrar_tienda (nombre_tienda, ubicacion, telefono, horario) VALUES (?, ?, ?, ?)";

				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
					PreparedStatement ps = conexion.prepareStatement(sql);
					ps.setString(1, nombre_tienda);
					ps.setString(2, ubicacion);
					ps.setString(3, telefono);
					ps.setString(4, horario);

					ps.executeUpdate();
					ps.close();
					conexion.close();

					JOptionPane.showMessageDialog(null, "Tienda guardada correctamente.");
				} catch (ClassNotFoundException | SQLException e) {
					JOptionPane.showMessageDialog(null, "Error al guardar: " + e.getMessage());
				}
			}
		});
	}
}

