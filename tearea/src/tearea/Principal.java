package tearea;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.Color;

public class Principal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Principal frame = new Principal();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public Principal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 550, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(230, 240, 250)); 
		panel.setBounds(0, 0, 534, 461);
		contentPane.add(panel);
		panel.setLayout(null);

		JLabel lblTitulo = new JLabel("Bienvenido a MAPCENT", SwingConstants.CENTER);
		lblTitulo.setForeground(new Color(25, 50, 100)); 
		lblTitulo.setFont(new Font("Segoe UI Semibold", Font.BOLD, 28));
		lblTitulo.setBounds(50, 20, 430, 40);
		panel.add(lblTitulo);

		JLabel lblPregunta = new JLabel("¿Eres usuario de alguna tienda o visitante del centro comercial?", SwingConstants.CENTER);
		lblPregunta.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblPregunta.setForeground(new Color(50, 50, 50));
		lblPregunta.setBounds(25, 70, 480, 25);
		panel.add(lblPregunta);

		JLabel lblImagen = new JLabel("");
		lblImagen.setIcon(new ImageIcon("C:\\Users\\glady\\Pictures\\CENT,,,G.png"));
		lblImagen.setBounds(210, 100, 108, 93);
		panel.add(lblImagen);

		
		Color btnColor = new Color(70, 130, 180); 
		Color txtColor = Color.WHITE;

		JButton btnNewButton = new JButton("Registrar Tienda");
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnNewButton.setBackground(btnColor);
		btnNewButton.setForeground(txtColor);
		btnNewButton.setBounds(192, 200, 180, 40);
		panel.add(btnNewButton);
		btnNewButton.addActionListener(e -> {
			Registrar_tienda guardadosFrame = new Registrar_tienda();
			guardadosFrame.setVisible(true);
			dispose();
		});

		JButton btnVisitante = new JButton("Visitante");
		btnVisitante.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnVisitante.setForeground(txtColor);
		btnVisitante.setBackground(new Color(100, 149, 237));
		btnVisitante.setBounds(192, 250, 180, 40);
		panel.add(btnVisitante);
		btnVisitante.addActionListener(e -> {
			Visitante guardadosFrame = new Visitante();
			guardadosFrame.setVisible(true);
			dispose();
		});

		JButton btnRegistrarAdministrador = new JButton("Registrar Administrador");
		btnRegistrarAdministrador.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnRegistrarAdministrador.setForeground(txtColor);
		btnRegistrarAdministrador.setBackground(new Color(72, 61, 139));
		btnRegistrarAdministrador.setBounds(192, 300, 180, 40);
		panel.add(btnRegistrarAdministrador);
		btnRegistrarAdministrador.addActionListener(e -> {
			Registro_Admin guardadosFrame = new Registro_Admin();
			guardadosFrame.setVisible(true);
			dispose();
		});

		JButton btnRegistroDeProducto = new JButton("Registro de Producto");
		btnRegistroDeProducto.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnRegistroDeProducto.setForeground(txtColor);
		btnRegistroDeProducto.setBackground(new Color(95, 158, 160));
		btnRegistroDeProducto.setBounds(192, 350, 180, 40);
		panel.add(btnRegistroDeProducto);
		btnRegistroDeProducto.addActionListener(e -> {
			Registrar_Producto guardadosFrame = new Registrar_Producto();
			guardadosFrame.setVisible(true);
			dispose();
		});

		JButton btnVerRegistros = new JButton("Ver Registros");
		btnVerRegistros.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnVerRegistros.setForeground(txtColor);
		btnVerRegistros.setBackground(new Color(32, 178, 170));
		btnVerRegistros.setBounds(192, 400, 180, 40);
		panel.add(btnVerRegistros);
		btnVerRegistros.addActionListener(e -> {
			Ver_Registros guardadosFrame = new Ver_Registros();
			guardadosFrame.setVisible(true);
			dispose();
		});
	}
}
