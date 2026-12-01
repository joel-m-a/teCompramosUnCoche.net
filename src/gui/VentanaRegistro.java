package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import domain.GestorUsuarios;
import domain.Usuario;

public class VentanaRegistro extends JFrame {
	private static final long serialVersionUID = 1L;

	private JTextField txtUsuario;
	private JPasswordField txtPassword;
	private JPasswordField txtRepetir;
	private JButton btnRegistrar;
	private JButton btnVolver;

	public VentanaRegistro() {
		setTitle("Registro");
		setSize(380, 250);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new GridLayout(4, 2, 10, 10));

		add(new JLabel("  Usuario:"));
		txtUsuario = new JTextField();
		add(txtUsuario);

		add(new JLabel("  Contraseña:"));
		txtPassword = new JPasswordField();
		add(txtPassword);

		add(new JLabel("  Repetir contraseña:"));
		txtRepetir = new JPasswordField();
		add(txtRepetir);

		btnVolver = new JButton("Volver");
		btnRegistrar = new JButton("Registrarse");
		add(btnVolver);
		add(btnRegistrar);

		btnVolver.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaLogin login = new VentanaLogin();
				login.setVisible(true);
				dispose();
			}
		});

		btnRegistrar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
			//	String usuario = txtUsuario.getText();
			//	String password = new String(txtPassword.getPassword());
			//	String repetir = new String(txtRepetir.getPassword());

			//	if (usuario.equals("") || password.equals("")) {
			//		JOptionPane.showMessageDialog(null, "Rellena todos los campos");
			//	} else if (!password.equals(repetir)) {
			//		JOptionPane.showMessageDialog(null, "Las contraseñas no coinciden");
			//	} else {
			//		Usuario nuevo = new Usuario(usuario, password, "CLIENTE");
			//		boolean guardado = GestorUsuarios.registrar(nuevo);

			//		if (guardado) {
			//			JOptionPane.showMessageDialog(null, "Cuenta creada");
			//			VentanaLogin login = new VentanaLogin();
			//			login.setVisible(true);
			//			dispose();
			//		} else {
			//			JOptionPane.showMessageDialog(null, "Ese usuario ya existe");
			//		}
			//	}

				
				
				// DESCOMENTAR EL BLOQUE DE ARRIBA PARA USAR LA VALIDACIÓN Y BORRAR LO DE ABAJO
				
				
				JOptionPane.showMessageDialog(null, "Cuenta creada");
				VentanaLogin login = new VentanaLogin();
				login.setVisible(true);
				dispose();
			}
		});
		
	}
}