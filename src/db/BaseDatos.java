package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class BaseDatos {

	
	private static final String URL = "jdbc:sqlite:concesionario.db";

	public static Connection conectar() throws SQLException {
	    try {
	        Class.forName("org.sqlite.JDBC");
	    } catch (ClassNotFoundException e) {
	        throw new SQLException("No se encontró la clase del driver SQLite", e);
	    }
	    return DriverManager.getConnection(URL);
	}


	public static void inicializarBD() {
		String sqlTablaUsuarios = "CREATE TABLE IF NOT EXISTS usuarios ("
				+ "usuario TEXT PRIMARY KEY, "
				+ "password TEXT NOT NULL, "
				+ "rol TEXT NOT NULL"
				+ ");";

		String sqlAdmin = "INSERT OR IGNORE INTO usuarios (usuario, password, rol) "
				+ "VALUES ('admin', 'admin', 'ADMIN');";

		String sqlTablaCoches = "CREATE TABLE IF NOT EXISTS coches ("
				+ "id INTEGER PRIMARY KEY AUTOINCREMENT, "
				+ "marca TEXT NOT NULL, "
				+ "cv INTEGER NOT NULL, "
				+ "color TEXT NOT NULL, "
				+ "anio INTEGER NOT NULL"
				+ ");";
		
		String sqlTablaFavoritos = "CREATE TABLE IF NOT EXISTS favoritos ("
				+ "usuario TEXT NOT NULL, "
				+ "marca TEXT NOT NULL, "
				+ "cv INTEGER NOT NULL, "
				+ "color TEXT NOT NULL, "
				+ "anio INTEGER NOT NULL, "
				+ "PRIMARY KEY (usuario, marca, cv, color, anio)"
				+ ");";

		String sqlTablaCompras = "CREATE TABLE IF NOT EXISTS compras ("
				+ "id INTEGER PRIMARY KEY AUTOINCREMENT, "
				+ "usuario TEXT NOT NULL, "
				+ "marca TEXT NOT NULL, "
				+ "cv INTEGER NOT NULL, "
				+ "color TEXT NOT NULL, "
				+ "anio INTEGER NOT NULL, "
				+ "fecha TEXT DEFAULT CURRENT_TIMESTAMP"
				+ ");";

		try (Connection conn = conectar();
			 Statement stmt = conn.createStatement()) {

			stmt.execute(sqlTablaUsuarios);
			stmt.execute(sqlAdmin);
			stmt.execute(sqlTablaCoches);
			stmt.execute(sqlTablaFavoritos);
			stmt.execute(sqlTablaCompras);

			ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM coches");
			if (rs.next() && rs.getInt("total") == 0) {
				String sqlInsertCoches = "INSERT INTO coches (marca, cv, color, anio) VALUES "
						
						+ "('Ferrari', 670, 'Rojo', 2021),"
						+ "('Ferrari', 800, 'Amarillo', 2023),"
						+ "('Ferrari', 620, 'Negro', 2020),"
						+ "('Ferrari', 720, 'Rojo', 2022),"
						+ "('Ferrari', 830, 'Gris', 2024),"
						+ "('Ferrari', 1000, 'Rojo', 2023),"
						+ "('Ferrari', 600, 'Blanco', 2019),"
						+ "('Ferrari', 660, 'Azul', 2020),"
						+ "('Ferrari', 710, 'Plata', 2021),"
						+ "('Ferrari', 790, 'Verde', 2022),"
						+ "('Ferrari', 725, 'Rojo', 2023),"
						+ "('Ferrari', 812, 'Negro', 2021),"
						+ "('Ferrari', 640, 'Azul', 2024),"
						+ "('Ferrari', 963, 'Rojo', 2018),"
						+ "('Ferrari', 690, 'Blanco', 2022),"
						
						+ "('Lamborghini', 740, 'Amarillo', 2022),"
						+ "('Lamborghini', 640, 'Verde', 2021),"
						+ "('Lamborghini', 770, 'Naranja', 2024),"
						+ "('Lamborghini', 610, 'Blanco', 2020),"
						+ "('Lamborghini', 780, 'Negro', 2023),"
						+ "('Lamborghini', 1015, 'Naranja', 2024),"
						+ "('Lamborghini', 650, 'Gris', 2022),"
						+ "('Lamborghini', 700, 'Rojo', 2019),"
						+ "('Lamborghini', 640, 'Azul', 2021),"
						+ "('Lamborghini', 819, 'Verde', 2023),"
						+ "('Lamborghini', 666, 'Amarillo', 2023),"
						+ "('Lamborghini', 580, 'Blanco', 2019),"
						+ "('Lamborghini', 750, 'Morado', 2021),"
						+ "('Lamborghini', 610, 'Verde', 2022),"
						+ "('Lamborghini', 800, 'Negro', 2024),"
						
						+ "('Porsche', 520, 'Negro', 2020),"
						+ "('Porsche', 650, 'Blanco', 2023),"
						+ "('Porsche', 450, 'Azul', 2021),"
						+ "('Porsche', 510, 'Verde', 2022),"
						+ "('Porsche', 525, 'Plata', 2024),"
						+ "('Porsche', 385, 'Rojo', 2020),"
						+ "('Porsche', 480, 'Gris', 2022),"
						+ "('Porsche', 700, 'Amarillo', 2019),"
						+ "('Porsche', 761, 'Blanco', 2023),"
						+ "('Porsche', 500, 'Naranja', 2021),"
						+ "('Porsche', 420, 'Azul', 2022),"
						+ "('Porsche', 580, 'Gris', 2021),"
						+ "('Porsche', 640, 'Negro', 2024),"
						+ "('Porsche', 300, 'Rojo', 2020),"
						+ "('Porsche', 887, 'Plata', 2018),"
						
						+ "('Aston Martin', 510, 'Verde', 2023),"
						+ "('Aston Martin', 725, 'Gris', 2022),"
						+ "('Aston Martin', 639, 'Negro', 2021),"
						+ "('Aston Martin', 707, 'Plata', 2023),"
						+ "('Aston Martin', 680, 'Verde', 2024),"
						+ "('Aston Martin', 535, 'Azul', 2020),"
						+ "('Aston Martin', 770, 'Rojo', 2023),"
						+ "('Aston Martin', 608, 'Blanco', 2019),"
						+ "('Aston Martin', 665, 'Verde', 2024),"
						+ "('Aston Martin', 550, 'Gris', 2021),"
						+ "('Aston Martin', 700, 'Negro', 2022),"
						+ "('Aston Martin', 1155, 'Verde', 2023),"
						
						+ "('McLaren', 720, 'Naranja', 2021),"
						+ "('McLaren', 765, 'Gris', 2022),"
						+ "('McLaren', 680, 'Azul', 2023),"
						+ "('McLaren', 620, 'Blanco', 2021),"
						+ "('McLaren', 750, 'Amarillo', 2024),"
						+ "('McLaren', 800, 'Negro', 2020),"
						+ "('McLaren', 570, 'Rojo', 2019),"
						+ "('McLaren', 600, 'Verde', 2020),"
						+ "('McLaren', 815, 'Naranja', 2022),"
						+ "('McLaren', 1050, 'Plata', 2021),"
						
						+ "('Audi', 600, 'Gris', 2022),"
						+ "('Audi', 620, 'Azul', 2023),"
						+ "('Audi', 450, 'Rojo', 2021),"
						+ "('Audi', 400, 'Negro', 2022),"
						+ "('Audi', 630, 'Verde', 2024),"
						+ "('Audi', 570, 'Blanco', 2020),"
						+ "('Audi', 540, 'Amarillo', 2019),"
						+ "('Audi', 605, 'Negro', 2021),"
						+ "('Audi', 646, 'Gris', 2023),"
						+ "('Audi', 310, 'Azul', 2022),"
						
						+ "('BMW', 510, 'Azul', 2023),"
						+ "('BMW', 625, 'Negro', 2022),"
						+ "('BMW', 460, 'Rojo', 2023),"
						+ "('BMW', 550, 'Gris', 2024),"
						+ "('BMW', 374, 'Blanco', 2021),"
						+ "('BMW', 635, 'Verde', 2022),"
						+ "('BMW', 410, 'Naranja', 2020),"
						+ "('BMW', 653, 'Negro', 2023),"
						+ "('BMW', 530, 'Plata', 2021),"
						+ "('BMW', 480, 'Azul', 2024),"
						
						+ "('Mercedes-AMG', 585, 'Plata', 2021),"
						+ "('Mercedes-AMG', 730, 'Gris', 2022),"
						+ "('Mercedes-AMG', 421, 'Amarillo', 2023),"
						+ "('Mercedes-AMG', 639, 'Negro', 2022),"
						+ "('Mercedes-AMG', 816, 'Rojo', 2024),"
						+ "('Mercedes-AMG', 476, 'Blanco', 2020),"
						+ "('Mercedes-AMG', 510, 'Azul', 2021),"
						+ "('Mercedes-AMG', 612, 'Gris', 2023),"
						+ "('Mercedes-AMG', 680, 'Negro', 2024),"
						+ "('Mercedes-AMG', 1063, 'Plata', 2023),"
						
						+ "('Maserati', 630, 'Azul', 2022),"
						+ "('Maserati', 550, 'Blanco', 2023),"
						+ "('Maserati', 580, 'Negro', 2021),"
						+ "('Maserati', 460, 'Gris', 2020),"
						+ "('Maserati', 530, 'Rojo', 2023),"
						+ "('Maserati', 750, 'Amarillo', 2024),"
						
						+ "('Lotus', 405, 'Amarillo', 2023),"
						+ "('Lotus', 360, 'Verde', 2022),"
						+ "('Lotus', 905, 'Negro', 2024),"
						+ "('Alfa Romeo', 510, 'Rojo', 2022),"
						+ "('Alfa Romeo', 540, 'Verde', 2021),"
						+ "('Alfa Romeo', 280, 'Blanco', 2023),"
						+ "('Jaguar', 575, 'Azul', 2022),"
						+ "('Jaguar', 450, 'Gris', 2021),"
						+ "('Jaguar', 550, 'Negro', 2020),"
						
						+ "('Nissan', 570, 'Plata', 2021),"
						+ "('Nissan', 600, 'Blanco', 2023),"
						+ "('Lexus', 477, 'Azul', 2022),"
						+ "('Lexus', 560, 'Amarillo', 2019),"
						
						+ "('Bugatti', 1500, 'Azul', 2020),"
						+ "('Bugatti', 1600, 'Negro', 2023),"
						+ "('Koenigsegg', 1600, 'Blanco', 2022),"
						+ "('Pagani', 864, 'Plata', 2023);";

				stmt.executeUpdate(sqlInsertCoches);
			}

		} catch (SQLException e) {
			System.err.println("Error al inicializar la base de datos: " + e.getMessage());
		}
	}
}
