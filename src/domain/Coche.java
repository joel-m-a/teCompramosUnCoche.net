package domain;

public class Coche {
	public int id;
	public String marca;
	public int cv;
	public String color;
	public int anio;
	public double precio;

	public Coche() {
	}

	public Coche(int id, String marca, int cv, String color, int anio, double precio) {
		this.id = id;
		this.marca = marca;
		this.cv = cv;
		this.color = color;
		this.anio = anio;
		this.precio = precio;
	}

	// Constructor sin ID (para insertar un coche nuevo desde VentanaAdmin)
	public Coche(String marca, int cv, String color, int anio, double precio) {
		this.marca = marca;
		this.cv = cv;
		this.color = color;
		this.anio = anio;
		this.precio = precio;
	}

	//constructor antiguo de 4 parámetros (se quitará en un futuro)
	public Coche(String marca, int cv, String color, int anio) {
		this.marca = marca;
		this.cv = cv;
		this.color = color;
		this.anio = anio;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getCv() {
		return cv;
	}

	public void setCv(int cv) {
		this.cv = cv;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getAnio() {
		return anio;
	}

	public void setAnio(int anio) {
		this.anio = anio;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	@Override
	public String toString() {
		return marca + " (" + cv + " CV, " + color + ", " + anio + ") - " + precio + " €";
	}
}
