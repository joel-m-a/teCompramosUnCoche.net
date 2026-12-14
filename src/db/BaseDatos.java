package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import domain.Coche;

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
				+ "anio INTEGER NOT NULL, "
				+ "precio REAL NOT NULL"
				+ ");";

		String sqlTablaFavoritos = "CREATE TABLE IF NOT EXISTS favoritos ("
				+ "usuario TEXT NOT NULL, "
				+ "marca TEXT NOT NULL, "
				+ "cv INTEGER NOT NULL, "
				+ "color TEXT NOT NULL, "
				+ "anio INTEGER NOT NULL, "
				+ "precio REAL NOT NULL, "
				+ "PRIMARY KEY (usuario, marca, cv, color, anio)"
				+ ");";

		String sqlTablaCompras = "CREATE TABLE IF NOT EXISTS compras ("
				+ "id INTEGER PRIMARY KEY AUTOINCREMENT, "
				+ "usuario TEXT NOT NULL, "
				+ "marca TEXT NOT NULL, "
				+ "cv INTEGER NOT NULL, "
				+ "color TEXT NOT NULL, "
				+ "anio INTEGER NOT NULL, "
				+ "precio REAL NOT NULL, "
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
				String sqlInsertCoches = "INSERT INTO coches (marca, cv, color, anio, precio) VALUES "

						+ "('Ferrari 488 GTB', 670, 'Rojo', 2021, 240000),"
						+ "('Ferrari 488 GTB', 670, 'Amarillo', 2021, 242000),"
						+ "('Ferrari 488 GTB', 670, 'Blanco', 2021, 239000),"
						+ "('Ferrari 812 Superfast', 800, 'Amarillo', 2023, 350000),"
						+ "('Ferrari Roma', 620, 'Negro', 2020, 210000),"
						+ "('Ferrari Roma', 620, 'Rojo', 2022, 225000),"
						+ "('Ferrari Roma', 620, 'Blanco', 2021, 218000),"
						+ "('Ferrari Roma', 620, 'Rojo', 2022, 225000),"
						+ "('Ferrari F8 Tributo', 720, 'Rojo', 2022, 280000),"
						+ "('Ferrari 296 GTB', 830, 'Gris', 2024, 390000),"
						+ "('Ferrari SF90 Stradale', 1000, 'Rojo', 2023, 480000),"
						+ "('Ferrari Portofino', 600, 'Blanco', 2019, 195000),"
						+ "('Ferrari 488 Spider', 660, 'Azul', 2020, 225000),"
						+ "('Ferrari 488 Pista', 710, 'Plata', 2021, 260000),"
						+ "('Ferrari 812 GTS', 790, 'Verde', 2022, 330000),"
						+ "('Ferrari Purosangue', 725, 'Rojo', 2023, 310000),"
						+ "('Ferrari 812 Competizione', 812, 'Negro', 2021, 340000),"
						+ "('Ferrari Roma Spider', 640, 'Azul', 2024, 270000),"
						+ "('Ferrari LaFerrari', 963, 'Rojo', 2018, 1200000),"
						+ "('Ferrari GTC4Lusso', 690, 'Blanco', 2022, 255000),"

						+ "('Lamborghini Aventador S', 740, 'Amarillo', 2022, 320000),"
						+ "('Lamborghini Huracán EVO', 640, 'Verde', 2021, 245000),"
						+ "('Lamborghini Huracán EVO', 640, 'Naranja', 2022, 250000),"
						+ "('Lamborghini Huracán EVO', 640, 'Negro', 2021, 243000),"
						+ "('Lamborghini Aventador SVJ', 770, 'Naranja', 2024, 410000),"
						+ "('Lamborghini Huracán LP 610-4', 610, 'Blanco', 2020, 215000),"
						+ "('Lamborghini Aventador Ultimae', 780, 'Negro', 2023, 380000),"
						+ "('Lamborghini Revuelto', 1015, 'Naranja', 2024, 520000),"
						+ "('Lamborghini Urus', 650, 'Gris', 2022, 260000),"
						+ "('Lamborghini Urus', 650, 'Gris', 2022, 260000),"
						+ "('Lamborghini Aventador LP 700-4', 700, 'Rojo', 2019, 275000),"
						+ "('Lamborghini Huracán STO', 640, 'Azul', 2021, 240000),"
						+ "('Lamborghini Sián FKP 37', 819, 'Verde', 2023, 450000),"
						+ "('Lamborghini Urus Performante', 666, 'Amarillo', 2023, 290000),"
						+ "('Lamborghini Huracán RWD', 580, 'Blanco', 2019, 190000),"
						+ "('Lamborghini Aventador SV', 750, 'Morado', 2021, 335000),"
						+ "('Lamborghini Huracán Tecnica', 610, 'Verde', 2022, 230000),"
						+ "('Lamborghini Urus SE', 800, 'Negro', 2024, 430000),"

						+ "('Porsche 911 GT3 RS (991)', 520, 'Negro', 2020, 145000),"
						+ "('Porsche 911 Turbo S', 650, 'Blanco', 2023, 235000),"
						+ "('Porsche 911 Turbo S', 650, 'Negro', 2023, 237000),"
						+ "('Porsche 911 Turbo S', 650, 'Azul', 2024, 242000),"
						+ "('Porsche 911 Carrera S', 450, 'Azul', 2021, 130000),"
						+ "('Porsche 911 GT3', 510, 'Verde', 2022, 185000),"
						+ "('Porsche 911 GT3', 510, 'Amarillo', 2022, 187000),"
						+ "('Porsche 911 GT3 RS', 525, 'Plata', 2024, 250000),"
						+ "('Porsche 911 Carrera', 385, 'Rojo', 2020, 110000),"
						+ "('Porsche 911 Carrera GTS', 480, 'Gris', 2022, 155000),"
						+ "('Porsche 911 GT2 RS', 700, 'Amarillo', 2019, 290000),"
						+ "('Porsche Taycan Turbo S', 761, 'Blanco', 2023, 195000),"
						+ "('Porsche 718 Cayman GT4 RS', 500, 'Naranja', 2021, 165000),"
						+ "('Porsche 718 Cayman GT4', 420, 'Azul', 2022, 125000),"
						+ "('Porsche 911 Turbo', 580, 'Gris', 2021, 180000),"
						+ "('Porsche Cayenne Turbo GT', 640, 'Negro', 2024, 240000),"
						+ "('Porsche 718 Cayman', 300, 'Rojo', 2020, 75000),"
						+ "('Porsche 918 Spyder', 887, 'Plata', 2018, 950000),"

						+ "('Aston Martin Vantage', 510, 'Verde', 2023, 190000),"
						+ "('Aston Martin Vantage', 510, 'Gris', 2023, 192000),"
						+ "('Aston Martin DBS Superleggera', 725, 'Gris', 2022, 285000),"
						+ "('Aston Martin DB11 AMR', 639, 'Negro', 2021, 210000),"
						+ "('Aston Martin DBX707', 707, 'Plata', 2023, 250000),"
						+ "('Aston Martin DB12', 680, 'Verde', 2024, 245000),"
						+ "('Aston Martin Vantage F1 Edition', 535, 'Azul', 2020, 175000),"
						+ "('Aston Martin DBS 770 Ultimate', 770, 'Rojo', 2023, 340000),"
						+ "('Aston Martin DB11 V12', 608, 'Blanco', 2019, 180000),"
						+ "('Aston Martin Vantage V8', 665, 'Verde', 2024, 230000),"
						+ "('Aston Martin DBX', 550, 'Gris', 2021, 185000),"
						+ "('Aston Martin V12 Vantage', 700, 'Negro', 2022, 265000),"
						+ "('Aston Martin Valkyrie', 1155, 'Verde', 2023, 1500000),"

						+ "('McLaren 720S', 720, 'Naranja', 2021, 260000),"
						+ "('McLaren 720S', 720, 'Negro', 2021, 262000),"
						+ "('McLaren 765LT', 765, 'Gris', 2022, 340000),"
						+ "('McLaren Artura', 680, 'Azul', 2023, 255000),"
						+ "('McLaren GT', 620, 'Blanco', 2021, 220000),"
						+ "('McLaren 750S', 750, 'Amarillo', 2024, 315000),"
						+ "('McLaren Senna', 800, 'Negro', 2020, 650000),"
						+ "('McLaren 570S', 570, 'Rojo', 2019, 170000),"
						+ "('McLaren 600LT', 600, 'Verde', 2020, 205000),"
						+ "('McLaren Elva', 815, 'Naranja', 2022, 780000),"
						+ "('McLaren Speedtail', 1050, 'Plata', 2021, 1100000),"

						+ "('Audi RS6 Avant', 600, 'Gris', 2022, 135000),"
						+ "('Audi RS6 Avant', 600, 'Negro', 2022, 136000),"
						+ "('Audi R8 V10 Performance', 620, 'Azul', 2023, 195000),"
						+ "('Audi RS5 Coupé', 450, 'Rojo', 2021, 95000),"
						+ "('Audi RS3 Sportback', 400, 'Negro', 2022, 75000),"
						+ "('Audi RS6 Avant Performance', 630, 'Verde', 2024, 155000),"
						+ "('Audi R8 V10 RWD', 570, 'Blanco', 2020, 150000),"
						+ "('Audi R8 V10', 540, 'Amarillo', 2019, 130000),"
						+ "('Audi RS7 Sportback', 605, 'Negro', 2021, 125000),"
						+ "('Audi RS e-tron GT', 646, 'Gris', 2023, 160000),"
						+ "('Audi S3', 310, 'Azul', 2022, 55000),"

						+ "('BMW M3 Competition', 510, 'Azul', 2023, 115000),"
						+ "('BMW M3 Competition', 510, 'Negro', 2023, 116000),"
						+ "('BMW M3 Competition', 510, 'Rojo', 2024, 119000),"
						+ "('BMW M5 Competition', 625, 'Negro', 2022, 145000),"
						+ "('BMW M2', 460, 'Rojo', 2023, 95000),"
						+ "('BMW M4 CS', 550, 'Gris', 2024, 130000),"
						+ "('BMW M340i', 374, 'Blanco', 2021, 70000),"
						+ "('BMW M5 CS', 635, 'Verde', 2022, 175000),"
						+ "('BMW M2 Competition', 410, 'Naranja', 2020, 80000),"
						+ "('BMW XM', 653, 'Negro', 2023, 180000),"
						+ "('BMW M850i', 530, 'Plata', 2021, 105000),"
						+ "('BMW M4', 480, 'Azul', 2024, 110000),"

						+ "('Mercedes-AMG GT R', 585, 'Plata', 2021, 185000),"
						+ "('Mercedes-AMG GT R', 585, 'Verde', 2021, 188000),"
						+ "('Mercedes-AMG GT Black Series', 730, 'Gris', 2022, 310000),"
						+ "('Mercedes-AMG A 45 S', 421, 'Amarillo', 2023, 75000),"
						+ "('Mercedes-AMG GT 63 S', 639, 'Negro', 2022, 190000),"
						+ "('Mercedes-AMG GT 63 S E Performance', 816, 'Rojo', 2024, 235000),"
						+ "('Mercedes-AMG C 63', 476, 'Blanco', 2020, 95000),"
						+ "('Mercedes-AMG C 63 S', 510, 'Azul', 2021, 110000),"
						+ "('Mercedes-AMG E 63 S', 612, 'Gris', 2023, 165000),"
						+ "('Mercedes-AMG C 63 S E Performance', 680, 'Negro', 2024, 210000),"
						+ "('Mercedes-AMG ONE', 1063, 'Plata', 2023, 1800000),"

						+ "('Maserati MC20', 630, 'Azul', 2022, 245000),"
						+ "('Maserati GranTurismo Trofeo', 550, 'Blanco', 2023, 140000),"
						+ "('Maserati Levante Trofeo', 580, 'Negro', 2021, 155000),"
						+ "('Maserati GranTurismo Sport', 460, 'Gris', 2020, 115000),"
						+ "('Maserati Grecale Trofeo', 530, 'Rojo', 2023, 135000),"
						+ "('Maserati GranTurismo Folgore', 750, 'Amarillo', 2024, 310000),"

						+ "('Lotus Emira V6', 405, 'Amarillo', 2023, 105000),"
						+ "('Lotus Emira i4', 360, 'Verde', 2022, 95000),"
						+ "('Lotus Eletre R', 905, 'Negro', 2024, 160000),"
						+ "('Alfa Romeo Giulia Quadrifoglio', 510, 'Rojo', 2022, 100000),"
						+ "('Alfa Romeo Giulia GTA', 540, 'Verde', 2021, 145000),"
						+ "('Alfa Romeo Giulia Veloce', 280, 'Blanco', 2023, 60000),"
						+ "('Jaguar F-Type R', 575, 'Azul', 2022, 120000),"
						+ "('Jaguar F-Type P450', 450, 'Gris', 2021, 90000),"
						+ "('Jaguar F-Pace SVR', 550, 'Negro', 2020, 105000),"

						+ "('Nissan GT-R', 570, 'Plata', 2021, 115000),"
						+ "('Nissan GT-R Nismo', 600, 'Blanco', 2023, 155000),"
						+ "('Lexus LC 500', 477, 'Azul', 2022, 105000),"
						+ "('Lexus LFA', 560, 'Amarillo', 2019, 320000),"

						+ "('Bugatti Chiron', 1500, 'Azul', 2020, 2500000),"
						+ "('Bugatti Chiron', 1500, 'Azul', 2020, 2500000),"
						+ "('Bugatti Chiron Super Sport', 1600, 'Negro', 2023, 3200000),"
						+ "('Koenigsegg Jesko', 1600, 'Blanco', 2022, 2900000),"
						+ "('Pagani Utopia', 864, 'Plata', 2023, 2700000);";

				stmt.executeUpdate(sqlInsertCoches);
			}

		} catch (SQLException e) {
			System.err.println("Error al inicializar la base de datos: " + e.getMessage());
		}
	}

	public static ArrayList<Coche> obtenerTodosLosCoches() {
		ArrayList<Coche> lista = new ArrayList<>();
		String sql = "SELECT id, marca, cv, color, anio, precio FROM coches";

		try (Connection conn = conectar();
			 Statement stmt = conn.createStatement();
			 ResultSet rs = stmt.executeQuery(sql)) {

			while (rs.next()) {
				Coche c = new Coche(
					rs.getInt("id"),
					rs.getString("marca"),
					rs.getInt("cv"),
					rs.getString("color"),
					rs.getInt("anio"),
					rs.getDouble("precio")
				);
				lista.add(c);
			}
		} catch (SQLException e) {
			System.err.println("Error al obtener coches: " + e.getMessage());
		}
		return lista;
	}

	public static ArrayList<Coche> filtrarCoches(String marca, String color, int potenciaMin, int anioMin, double precioMax) {
		ArrayList<Coche> lista = new ArrayList<>();
		String sql = "SELECT id, marca, cv, color, anio, precio FROM coches WHERE cv >= ? AND anio >= ? AND precio <= ?";

		if (!marca.equals("Todas")) {
			sql += " AND marca LIKE ?";
		}
		if (!color.equals("Todos")) {
			sql += " AND color = ?";
		}

		try (Connection conn = conectar();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {

			int indice = 1;
			pstmt.setInt(indice++, potenciaMin);
			pstmt.setInt(indice++, anioMin);
			pstmt.setDouble(indice++, precioMax);

			if (!marca.equals("Todas")) {
				pstmt.setString(indice++, marca + "%");
			}
			if (!color.equals("Todos")) {
				pstmt.setString(indice++, color);
			}

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					Coche c = new Coche(
						rs.getInt("id"),
						rs.getString("marca"),
						rs.getInt("cv"),
						rs.getString("color"),
						rs.getInt("anio"),
						rs.getDouble("precio")
					);
					lista.add(c);
				}
			}
		} catch (SQLException e) {
			System.err.println("Error al filtrar coches: " + e.getMessage());
		}
		return lista;
	}
	public static ArrayList<Coche> obtenerCochesPorModelo(String marca) {
		ArrayList<Coche> lista = new ArrayList<>();
		String sql = "SELECT id, marca, cv, color, anio, precio FROM coches WHERE marca = ?";

		try (Connection conn = conectar();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setString(1, marca);

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					Coche c = new Coche(
						rs.getInt("id"),
						rs.getString("marca"),
						rs.getInt("cv"),
						rs.getString("color"),
						rs.getInt("anio"),
						rs.getDouble("precio")
					);
					lista.add(c);
				}
			}
		} catch (SQLException e) {
			System.err.println("Error al obtener colores del modelo: " + e.getMessage());
		}
		return lista;
	}
}
