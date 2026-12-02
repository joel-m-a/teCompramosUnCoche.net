package main;

import db.BaseDatos;
import gui.VentanaLogin;

public class Main {

	public static void main(String[] args) {
		BaseDatos.inicializarBD();

		VentanaLogin ventanaLogin = new VentanaLogin();
		ventanaLogin.setVisible(true);
	}
}
