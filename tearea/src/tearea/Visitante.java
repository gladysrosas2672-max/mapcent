package tearea;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.*;

public class Visitante extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtBuscar;
	private JTable table;
	private DefaultTableModel tableModel;
	private JComboBox<String> comboCategoria;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Visitante frame = new Visitante();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Visitante() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 750, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(240, 245, 250));
		panel.setBounds(0, 0, 734, 461);
		contentPane.add(panel);
		panel.setLayout(null);

		JLabel lblTitulo = new JLabel("Visitante - Tiendas Registradas", SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Segoe UI Semibold", Font.BOLD, 24));
		lblTitulo.setForeground(new Color(25, 50, 100));
		lblTitulo.setBounds(80, 10, 580, 40);
		panel.add(lblTitulo);

		JLabel lblImagen = new JLabel("");
		lblImagen.setIcon(new ImageIcon("C:\\Users\\glady\\Pictures\\CENT,,,G.png"));
		lblImagen.setBounds(610, 60, 100, 100);
		panel.add(lblImagen);

		JLabel lblBuscar = new JLabel("Buscar tienda:");
		lblBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblBuscar.setBounds(30, 80, 120, 25);
		panel.add(lblBuscar);

		txtBuscar = new JTextField();
		txtBuscar.setBounds(150, 80, 200, 25);
		panel.add(txtBuscar);
		txtBuscar.setColumns(10);

		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.setBackground(new Color(70, 130, 180));
		btnBuscar.setForeground(Color.WHITE);
		btnBuscar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnBuscar.setBounds(360, 80, 100, 25);
		panel.add(btnBuscar);

		JLabel lblCategoria = new JLabel("Categoría:");
		lblCategoria.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblCategoria.setBounds(30, 120, 100, 25);
		panel.add(lblCategoria);

		comboCategoria = new JComboBox<>();
		comboCategoria.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		comboCategoria.setBounds(150, 120, 200, 25);
		panel.add(comboCategoria);

		comboCategoria.addItem("Todas");
		comboCategoria.addItem("Alimentos");
		comboCategoria.addItem("Electrónica");
		comboCategoria.addItem("Ropa");
		comboCategoria.addItem("Juguetes");
		comboCategoria.addItem("Zapatería");

		JButton btnFiltrar = new JButton("Filtrar");
		btnFiltrar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnFiltrar.setBackground(new Color(100, 149, 237));
		btnFiltrar.setForeground(Color.WHITE);
		btnFiltrar.setBounds(360, 120, 100, 25);
		panel.add(btnFiltrar);

		tableModel = new DefaultTableModel();
		tableModel.addColumn("Nombre de Tienda");

		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(30, 170, 670, 230);
		panel.add(scrollPane);

		JButton btnAyuda = new JButton("Ayuda");
		btnAyuda.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnAyuda.setBackground(new Color(32, 178, 170));
		btnAyuda.setForeground(Color.WHITE);
		btnAyuda.setBounds(30, 410, 120, 35);
		panel.add(btnAyuda);

		JButton btnInicio = new JButton("Inicio");
		btnInicio.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnInicio.setBackground(new Color(192, 192, 192));
		btnInicio.setBounds(600, 410, 100, 35);
		panel.add(btnInicio);
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Principal frame = new Principal();
				frame.setVisible(true);
				dispose();
			}
		});

		btnAyuda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(null,
					"Preguntas Frecuentes:\n"
					+ "1. ¿Cómo busco una tienda?\n"
					+ "   - Escribe el nombre en el campo y presiona 'Buscar'.\n"
					+ "2. ¿Cómo filtro por categoría?\n"
					+ "   - Selecciona una categoría y presiona 'Filtrar'.\n"
					+ "3. ¿Qué hago si no encuentro una tienda?\n"
					+ "   - Puede no estar registrada aún.\n",
					"Ayuda", JOptionPane.INFORMATION_MESSAGE);
			}
		});

		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				buscarTiendas(txtBuscar.getText());
			}
		});

		btnFiltrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String categoriaSeleccionada = (String) comboCategoria.getSelectedItem();
				if (categoriaSeleccionada != null && !categoriaSeleccionada.equals("Todas")) {
					filtrarPorCategoria(categoriaSeleccionada);
				} else {
					cargarTiendas();
				}
			}
		});

		cargarTiendas();
	}

	private void cargarTiendas() {
		tableModel.setRowCount(0);
		String url = "jdbc:mysql://localhost:3306/centro_comercial";
		String user = "root";
		String password = "";

		String query = "SELECT nombre FROM tiendas";

		try (Connection conn = DriverManager.getConnection(url, user, password);
			 PreparedStatement ps = conn.prepareStatement(query);
			 ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				tableModel.addRow(new Object[]{ rs.getString("nombre") });
			}

		} catch (SQLException ex) {
			JOptionPane.showMessageDialog(null, "Error al cargar tiendas: " + ex.getMessage());
		}
	}

	private void buscarTiendas(String nombre) {
		tableModel.setRowCount(0);
		String url = "jdbc:mysql://localhost:3306/centro_comercial";
		String user = "root";
		String password = "";

		String query = "SELECT nombre FROM tiendas WHERE nombre LIKE ?";

		try (Connection conn = DriverManager.getConnection(url, user, password);
			 PreparedStatement ps = conn.prepareStatement(query)) {

			ps.setString(1, "%" + nombre + "%");
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				tableModel.addRow(new Object[]{ rs.getString("nombre") });
			}

		} catch (SQLException ex) {
			JOptionPane.showMessageDialog(null, "Error al buscar tiendas: " + ex.getMessage());
		}
	}

	private void filtrarPorCategoria(String categoria) {
		tableModel.setRowCount(0);
		String url = "jdbc:mysql://localhost:3306/centro_comercial";
		String user = "root";
		String password = "";

		String query = "SELECT nombre FROM tiendas WHERE categoria = ?";

		try (Connection conn = DriverManager.getConnection(url, user, password);
			 PreparedStatement ps = conn.prepareStatement(query)) {

			ps.setString(1, categoria);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				tableModel.addRow(new Object[]{ rs.getString("nombre") });
			}

		} catch (SQLException ex) {
			JOptionPane.showMessageDialog(null, "Error al filtrar tiendas: " + ex.getMessage());
		}
	}
}
