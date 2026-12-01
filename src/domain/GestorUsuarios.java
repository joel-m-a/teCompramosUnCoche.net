package domain;

import java.util.ArrayList;

public class GestorUsuarios {

	private static ArrayList<Usuario> usuarios = new ArrayList<Usuario>();

	// devuelve true si el usuario ya existe
	public static boolean existe(String nombre) {
		for (int i = 0; i < usuarios.size(); i++) {
			if (usuarios.get(i).usuario.equals(nombre)) {
				return true;
			}
		}
		return false;
	}

	// devuelve true si se ha guardado, false si ya existía
	public static boolean registrar(Usuario nuevo) {
		if (existe(nuevo.usuario)) {
			return false;
		}
		usuarios.add(nuevo);
		return true;
	}

	// devuelve el usuario si el nombre y la contraseña coinciden, si no devuelve null
	public static Usuario validar(String nombre, String password) {
		for (int i = 0; i < usuarios.size(); i++) {
			Usuario u = usuarios.get(i);
			if (u.usuario.equals(nombre) && u.password.equals(password)) {
				return u;
			}
		}
		return null;
	}
}