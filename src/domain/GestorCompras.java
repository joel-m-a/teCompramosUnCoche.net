package domain;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import db.BaseDatos;

public class GestorCompras {
	
	public static void guardarCompra(String usuario, Coche coche) {
		String sql = "INSERT INTO compras (usuario, marca, cv, color, anio) VALUES (?, ?, ?, ?, ?)";

		try (Connection conn = BaseDatos.conectar();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setString(1, usuario);
			pstmt.setString(2, coche.marca);
			pstmt.setInt(3, coche.cv);
			pstmt.setString(4, coche.color);
			pstmt.setInt(5, coche.anio);
			pstmt.executeUpdate();

		} catch (SQLException e) {
			System.err.println("Error en guardarCompra(): " + e.getMessage());
		}
	}

	public static void anadirFavorito(String usuario, Coche coche) {
		String sql = "INSERT OR IGNORE INTO favoritos (usuario, marca, cv, color, anio) VALUES (?, ?, ?, ?, ?)";

		try (Connection conn = BaseDatos.conectar();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setString(1, usuario);
			pstmt.setString(2, coche.marca);
			pstmt.setInt(3, coche.cv);
			pstmt.setString(4, coche.color);
			pstmt.setInt(5, coche.anio);
			pstmt.executeUpdate();

		} catch (SQLException e) {
			System.err.println("Error en anadirFavorito(): " + e.getMessage());
		}
	}
}