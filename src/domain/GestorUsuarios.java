package domain;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.BaseDatos;

public class GestorUsuarios {
	static {
		BaseDatos.inicializarBD();
	}

	public static boolean existe(String nombre) {
		String sql = "SELECT usuario FROM usuarios WHERE usuario = ?";

		try (Connection conn = BaseDatos.conectar();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setString(1, nombre);
			ResultSet rs = pstmt.executeQuery();
			return rs.next(); // Devuelve true si encontró alguna fila

		} catch (SQLException e) {
			System.err.println("Error en existe(): " + e.getMessage());
			return false;
		}
	}

	public static boolean registrar(Usuario nuevo) {
		if (existe(nuevo.usuario)) {
			return false;
		}

		String sql = "INSERT INTO usuarios (usuario, password, rol) VALUES (?, ?, ?)";

		try (Connection conn = BaseDatos.conectar();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setString(1, nuevo.usuario);
			pstmt.setString(2, nuevo.password);
			pstmt.setString(3, nuevo.rol);
			pstmt.executeUpdate();
			return true;

		} catch (SQLException e) {
			System.err.println("Error en registrar(): " + e.getMessage());
			return false;
		}
	}

	public static Usuario validar(String nombre, String password) {
		String sql = "SELECT usuario, password, rol FROM usuarios WHERE usuario = ? AND password = ?";

		try (Connection conn = BaseDatos.conectar();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setString(1, nombre);
			pstmt.setString(2, password);
			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				String u = rs.getString("usuario");
				String p = rs.getString("password");
				String r = rs.getString("rol");
				return new Usuario(u, p, r);
			}

		} catch (SQLException e) {
			System.err.println("Error en validar(): " + e.getMessage());
		}

		return null;
	}
}