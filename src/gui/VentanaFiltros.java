package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import db.BaseDatos;
import domain.Coche;

public class VentanaFiltros extends JFrame {
	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaPrincipal;

	private JComboBox<String> comboMarca;
	private JComboBox<String> comboColor;
	private JTextField txtPotenciaMin;
	private JTextField txtAnioMin;
	private JSlider sliderPrecio;
	private JLabel lblValorPrecio;
	private JCheckBox chkRecursivo;

	private JLabel lblEstado;
	private JProgressBar barraProgreso;
	private JButton btnBuscar;
	private JButton btnLimpiar;

	public VentanaFiltros(VentanaPrincipal ventanaPrincipal) {
		this.ventanaPrincipal = ventanaPrincipal;

		setTitle("TeVendemosUnCoche.Net — Filtros de Búsqueda");
		setSize(480, 470);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(ventanaPrincipal);

		JPanel panelPrincipal = new JPanel(new BorderLayout(10, 12));
		panelPrincipal.setBackground(Color.WHITE);
		panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		setContentPane(panelPrincipal);

		
		// 1. CABECERA (NORTH)
		
		JLabel lblTitulo = new JLabel("Filtrar catálogo de vehículos");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
		lblTitulo.setForeground(new Color(45, 45, 45));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));
		panelPrincipal.add(lblTitulo, BorderLayout.NORTH);


		// 2. FORMULARIO DE FILTROS + SLIDER (CENTER)

		JPanel panelCentro = new JPanel(new BorderLayout(10, 12));
		panelCentro.setBackground(Color.WHITE);

		JPanel panelCampos = new JPanel(new GridLayout(5, 2, 10, 10));
		panelCampos.setBackground(Color.WHITE);

		panelCampos.add(new JLabel("Marca:"));
		String[] marcas = { "Todas", "Ferrari", "Lamborghini", "Porsche", "Aston Martin", "McLaren", "Audi", "BMW",
				"Mercedes-AMG", "Maserati", "Lotus", "Alfa Romeo", "Jaguar", "Nissan", "Lexus", "Bugatti",
				"Koenigsegg", "Pagani" };
		comboMarca = new JComboBox<>(marcas);
		panelCampos.add(comboMarca);

		panelCampos.add(new JLabel("Color:"));
		String[] colores = { "Todos", "Rojo", "Amarillo", "Negro", "Verde", "Azul", "Blanco", "Gris", "Plata",
				"Naranja", "Morado" };
		comboColor = new JComboBox<>(colores);
		panelCampos.add(comboColor);

		panelCampos.add(new JLabel("Potencia mínima (CV):"));
		txtPotenciaMin = new JTextField("0");
		panelCampos.add(txtPotenciaMin);

		panelCampos.add(new JLabel("Año desde:"));
		txtAnioMin = new JTextField("2018");
		panelCampos.add(txtAnioMin);

		panelCampos.add(new JLabel("Presupuesto exacto:"));
		chkRecursivo = new JCheckBox("Calcular combinaciones");
		chkRecursivo.setBackground(Color.WHITE);
		panelCampos.add(chkRecursivo);

		panelCentro.add(panelCampos, BorderLayout.NORTH);


		JPanel panelSlider = new JPanel(new BorderLayout(5, 5));
		panelSlider.setBackground(new Color(245, 247, 250));
		panelSlider.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(Color.LIGHT_GRAY),
				BorderFactory.createEmptyBorder(10, 12, 10, 12)));

		lblValorPrecio = new JLabel("Precio máximo: 3.500.000 €");
		lblValorPrecio.setFont(new Font("Arial", Font.BOLD, 13));
		lblValorPrecio.setForeground(new Color(33, 97, 178));

		sliderPrecio = new JSlider(0, 3500000, 3500000);
		sliderPrecio.setMinorTickSpacing(5000);
		sliderPrecio.setSnapToTicks(true);

		sliderPrecio.setBackground(new Color(245, 247, 250));
		sliderPrecio.setMajorTickSpacing(500000);
		sliderPrecio.setPaintTicks(true);

		JPanel panelExtremos = new JPanel(new BorderLayout());
		panelExtremos.setBackground(new Color(245, 247, 250));
		panelExtremos.add(new JLabel("0 €"), BorderLayout.WEST);
		panelExtremos.add(new JLabel("3.500.000 €"), BorderLayout.EAST);

		panelSlider.add(lblValorPrecio, BorderLayout.NORTH);
		panelSlider.add(sliderPrecio, BorderLayout.CENTER);
		panelSlider.add(panelExtremos, BorderLayout.SOUTH);

		panelCentro.add(panelSlider, BorderLayout.CENTER);
		panelPrincipal.add(panelCentro, BorderLayout.CENTER);


		// 3. PROGRESO Y BOTONES (SOUTH)

		JPanel panelInferior = new JPanel(new GridLayout(3, 1, 5, 6));
		panelInferior.setBackground(Color.WHITE);

		lblEstado = new JLabel("Listo para filtrar en la base de datos.", JLabel.CENTER);
		lblEstado.setFont(new Font("Arial", Font.PLAIN, 12));
		panelInferior.add(lblEstado);

		barraProgreso = new JProgressBar(0, 100);
		barraProgreso.setStringPainted(true);
		barraProgreso.setForeground(new Color(33, 97, 178));
		panelInferior.add(barraProgreso);

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
		panelBotones.setBackground(Color.WHITE);
		btnLimpiar = new JButton("Limpiar filtros");
		btnBuscar = new JButton("Aplicar filtros");
		panelBotones.add(btnLimpiar);
		panelBotones.add(btnBuscar);
		panelInferior.add(panelBotones);

		panelPrincipal.add(panelInferior, BorderLayout.SOUTH);


		// 4. EVENTOS

		sliderPrecio.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent e) {
				lblValorPrecio.setText("Precio máximo: " + formatearPrecio(sliderPrecio.getValue()));
			}
		});

		btnLimpiar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				comboMarca.setSelectedIndex(0);
				comboColor.setSelectedIndex(0);
				txtPotenciaMin.setText("0");
				txtAnioMin.setText("2018");
				sliderPrecio.setValue(3500000);
				chkRecursivo.setSelected(false);
				barraProgreso.setValue(0);
				lblEstado.setText("Filtros reiniciados.");

				if (ventanaPrincipal != null) {
					ArrayList<Coche> todos = BaseDatos.obtenerTodosLosCoches();
					ventanaPrincipal.actualizarTabla(convertirAFilas(todos));
				}
			}
		});

		btnBuscar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				iniciarBusquedaConHilo();
			}
		});
	}

	private void iniciarBusquedaConHilo() {
		int potenciaMin;
		int anioMin;

		try {
			potenciaMin = Integer.parseInt(txtPotenciaMin.getText().trim());
			anioMin = Integer.parseInt(txtAnioMin.getText().trim());
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Introduce números válidos en Potencia y Año.", "Error",
					JOptionPane.ERROR_MESSAGE);
			return;
		}

		final String marcaSeleccionada = (String) comboMarca.getSelectedItem();
		final String colorSeleccionado = (String) comboColor.getSelectedItem();
		final double precioMax = sliderPrecio.getValue();
		final boolean usarRecursividad = chkRecursivo.isSelected();

		btnBuscar.setEnabled(false);
		btnLimpiar.setEnabled(false);

		Thread hiloBusqueda = new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					for (int i = 0; i <= 100; i += 25) {
						final int progreso = i;
						SwingUtilities.invokeLater(new Runnable() {
							@Override
							public void run() {
								barraProgreso.setValue(progreso);
								lblEstado.setText("Consultando SQLite... " + progreso + "%");
							}
						});
						Thread.sleep(150);
					}


					ArrayList<Coche> cochesBD = BaseDatos.filtrarCoches(marcaSeleccionada, colorSeleccionado,
							potenciaMin, anioMin, precioMax);

					//si está marcada la recursividad, buscamos combinaciones que cuadren con el presupuesto
					final ArrayList<Coche> resultadoFinal;
					if (usarRecursividad) {
						ArrayList<Coche> combinacion = new ArrayList<>();
						buscarCombinacionRecursiva(cochesBD, 0, precioMax, new ArrayList<>(), combinacion);
						resultadoFinal = combinacion.isEmpty() ? cochesBD : combinacion;
					} else {
						resultadoFinal = cochesBD;
					}

					final ArrayList<Object[]> filasTabla = convertirAFilas(resultadoFinal);

					SwingUtilities.invokeLater(new Runnable() {
						@Override
						public void run() {
							btnBuscar.setEnabled(true);
							btnLimpiar.setEnabled(true);

							if (resultadoFinal.isEmpty()) {
								lblEstado.setText("No se encontraron coches con esos filtros.");
								JOptionPane.showMessageDialog(VentanaFiltros.this,
										"No hay vehículos que cumplan esos criterios.");
								return;
							}

							if (usarRecursividad) {
								JOptionPane.showMessageDialog(VentanaFiltros.this,
										"Combinación óptima encontrada (" + resultadoFinal.size()
												+ " vehículos) para un presupuesto de " + formatearPrecio(precioMax));
							}

							if (ventanaPrincipal != null) {
								ventanaPrincipal.actualizarTabla(filasTabla);
								dispose();
							} else {
								lblEstado.setText("Encontrados: " + resultadoFinal.size() + " coches.");
							}
						}
					});

				} catch (InterruptedException ex) {
					Thread.currentThread().interrupt();
				}
			}
		});

		hiloBusqueda.start();
	}

	
	// Algoritmo recursivo que busca hasta 3 coches cuya suma de precio se ajuste exactamente al presupuesto seleccionado en el JSlider.
	 
	private boolean buscarCombinacionRecursiva(ArrayList<Coche> disponibles, int indice, double presupuestoRestante,
			ArrayList<Coche> actual, ArrayList<Coche> mejorSolucion) {
		if (presupuestoRestante == 0 && !actual.isEmpty()) {
			mejorSolucion.clear();
			mejorSolucion.addAll(actual);
			return true;
		}
		if (indice >= disponibles.size() || presupuestoRestante < 0 || actual.size() >= 3) {
			return false;
		}

		Coche c = disponibles.get(indice);
		if (c.getPrecio() <= presupuestoRestante) {
			actual.add(c);
			if (buscarCombinacionRecursiva(disponibles, indice + 1, presupuestoRestante - c.getPrecio(), actual,
					mejorSolucion)) {
				return true;
			}
			actual.remove(actual.size() - 1);
		}

		return buscarCombinacionRecursiva(disponibles, indice + 1, presupuestoRestante, actual, mejorSolucion);
	}

	private ArrayList<Object[]> convertirAFilas(ArrayList<Coche> coches) {
		ArrayList<Object[]> filas = new ArrayList<>();
		for (Coche c : coches) {
			filas.add(new Object[] { c.getMarca(), c.getCv(), c.getColor(), c.getAnio(), c.getPrecio() });
		}
		return filas;
	}

	private String formatearPrecio(double precio) {
		DecimalFormat df = new DecimalFormat("#,###");
		return df.format(precio).replace(",", ".") + " €";
	}

	public static void main(String[] args) {
		BaseDatos.inicializarBD();
		new VentanaFiltros(null).setVisible(true);
	}
}
