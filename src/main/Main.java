package main;

import domain.GestorUsuarios;
import domain.Usuario;
import gui.VentanaLogin;

public class Main {

	public static void main(String[] args) {
		// usuario administrador de prueba
		GestorUsuarios.registrar(new Usuario("admin", "admin", "ADMIN"));

		VentanaLogin login = new VentanaLogin();
		login.setVisible(true);
	}
}