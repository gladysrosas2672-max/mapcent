package tearea;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.Color;
import java.sql.*;

public class Registrar_Producto extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Registrar_Producto frame = new Registrar_Producto();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public Registrar_Producto() {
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

		JLabel lblTitulo = new JLabel("Registro de Producto", SwingConstants.CENTER);
		lblTitulo.setForeground(new Color(25, 50, 100));
		lblTitulo.setFont(new Font("Segoe UI Semibold", Font.BOLD, 24));
		lblTitulo.setBounds(88, 30, 300, 40);
		panel.add(lblTitulo);

		
		Font labelFont = new Font("Segoe UI", Font.ITALIC, 15);
		Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
		Color labelColor = new Color(40, 40, 40);

		JLabel lblProducto = new JLabel("Producto:");
		lblProducto.setForeground(labelColor);
		lblProducto.setFont(labelFont);
		lblProducto.setBounds(68, 90, 100, 25);
		panel.add(lblProducto);

		textField = new JTextField();
		textField.setFont(fieldFont);
		textField.setBounds(178, 90, 250, 25);
		panel.add(textField);

		JLabel lblPrecio = new JLabel("Precio:");
		lblPrecio.setForeground(labelColor);
		lblPrecio.setFont(labelFont);
		lblPrecio.setBounds(68, 130, 100, 25);
		panel.add(lblPrecio);

		textField_1 = new JTextField();
		textField_1.setFont(fieldFont);
		textField_1.setBounds(178, 130, 250, 25);
		panel.add(textField_1);

		JLabel lblStock = new JLabel("Stock:");
		lblStock.setForeground(labelColor);
		lblStock.setFont(labelFont);
		lblStock.setBounds(68, 170, 100, 25);
		panel.add(lblStock);

		textField_2 = new JTextField();
		textField_2.setFont(fieldFont);
		textField_2.setBounds(178, 170, 250, 25);
		panel.add(textField_2);

		JLabel lblCategoria = new JLabel("Categoría:");
		lblCategoria.setForeground(labelColor);
		lblCategoria.setFont(labelFont);
		lblCategoria.setBounds(68, 210, 100, 25);
		panel.add(lblCategoria);

		textField_3 = new JTextField();
		textField_3.setFont(fieldFont);
		textField_3.setBounds(178, 210, 250, 25);
		panel.add(textField_3);

		
		JButton btnInicio = new JButton("Inicio");
		btnInicio.setBackground(new Color(70, 130, 180));
		btnInicio.setForeground(Color.WHITE);
		btnInicio.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnInicio.setBounds(68, 300, 150, 45);
		panel.add(btnInicio);
		btnInicio.addActionListener(e -> {
			Principal principal = new Principal();
			principal.setVisible(true);
			dispose();
		});

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setBackground(new Color(32, 178, 170));
		btnGuardar.setForeground(Color.WHITE);
		btnGuardar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnGuardar.setBounds(268, 300, 150, 45);
		panel.add(btnGuardar);
		btnGuardar.addActionListener(e -> {
			String producto = textField.getText();
			String precio = textField_1.getText();
			String stock = textField_2.getText();
			String categoria = textField_3.getText();

			if (producto.isEmpty() || precio.isEmpty() || stock.isEmpty() || categoria.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Por favor completa todos los campos.");
			} else {
				guardarRegistroProducto(producto, precio, stock, categoria);
			}
		});
	}

	private void guardarRegistroProducto(String producto, String precio, String stock, String categoria) {
		String url = "jdbc:mysql://localhost:3306/tarea";
		String usuario = "root";
		String contraseña = "1258";

		String sql = "INSERT INTO registrar_pro (producto, precio, stock, categoria) VALUES (?, ?, ?, ?)";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
			PreparedStatement ps = conexion.prepareStatement(sql);
			ps.setString(1, producto);
			ps.setString(2, precio);
			ps.setString(3, stock);
			ps.setString(4, categoria);

			ps.executeUpdate();
			ps.close();
			conexion.close();

			JOptionPane.showMessageDialog(null, "Producto guardado correctamente.");
		} catch (ClassNotFoundException | SQLException e) {
			JOptionPane.showMessageDialog(null, "Error al guardar: " + e.getMessage());
		}
	}
}
