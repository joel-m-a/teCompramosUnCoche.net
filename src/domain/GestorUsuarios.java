package domain;

import java.util.ArrayList;

public class GestorUsuarios {

	private static ArrayList<Usuario> usuarios = new ArrayList<Usuario>();
	
	public static boolean existe(String nombre) {
		for (int i = 0; i < usuarios.size(); i++) {
			if (usuarios.get(i).usuario.equals(nombre)) {
				return true;
			}
		}
		return false;
	}
	
	public static boolean registrar(Usuario nuevo) {
		if (existe(nuevo.usuario)) {
			return false;
		}
		usuarios.add(nuevo);
		return true;
	}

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