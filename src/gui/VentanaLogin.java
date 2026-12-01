package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import domain.GestorUsuarios;
import domain.Usuario;

public class VentanaLogin extends JFrame {
	private static final long serialVersionUID = 1L;

	private JTextField txtUsuario;
	private JPasswordField txtPassword;
	private JButton btnLogin;
	private JButton btnRegistro;
	private JButton btnCancelar;
	

	public VentanaLogin() {
		setTitle("Iniciar Sesión");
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

		btnCancelar = new JButton("Cancelar");
		btnLogin = new JButton("Iniciar Sesión");
		add(btnCancelar);
		add(btnLogin);
		
		add(new JLabel("  ¿No tienes cuenta?"));
		btnRegistro = new JButton("Registrarse");
		add(btnRegistro);

		btnCancelar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

		btnLogin.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
			//	String usuario = txtUsuario.getText();
			//	String password = new String(txtPassword.getPassword());

			//	Usuario u = GestorUsuarios.validar(usuario, password);

			//	if (u == null) {
			//		JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
			//	} else {
			//		VentanaPrincipal principal = new VentanaPrincipal(u);
			//		principal.setVisible(true);
			//		dispose();
			//	}

				Usuario u = new Usuario("admin", "admin", "ADMIN");   //DESCOMENTAR LO DE ARRIBA
				VentanaPrincipal principal = new VentanaPrincipal(u); //PARA TRABAJAR CON "VALIDAR
				principal.setVisible(true);                           // Y ELIMINAR/COMENTAR ESTE
				dispose();
			}
		});
		
		btnRegistro.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaRegistro registro = new VentanaRegistro();
				registro.setVisible(true);
				dispose();
			}
		});
	}

	public static void main(String[] args) {
		VentanaLogin v = new VentanaLogin();
		v.setVisible(true);
	}
}