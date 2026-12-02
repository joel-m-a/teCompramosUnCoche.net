package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class VentanaFiltros extends JFrame {
	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaPrincipal;

	private JComboBox<String> comboMarca;
	private JComboBox<String> comboColor;
	private JTextField txtPotenciaMin;
	private JTextField txtAñoMin;
	private JCheckBox chkRecursivo;

	private JLabel lblEstado;
	private JProgressBar barraProgreso;
	private JButton btnBuscar;
	private JButton btnLimpiar;

	public VentanaFiltros(VentanaPrincipal ventanaPrincipal) {
		this.ventanaPrincipal = ventanaPrincipal;

		setTitle("Filtros de Búsqueda");
		setSize(420, 380);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(ventanaPrincipal);
		setLayout(new BorderLayout(10, 10));

		JPanel panelFiltros = new JPanel(new GridLayout(5, 2, 10, 10));
		panelFiltros.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

		panelFiltros.add(new JLabel("Marca:"));
		String[] marcas = { "Todas", "Ferrari", "Lamborghini", "Porsche", "Aston Martin" };
		comboMarca = new JComboBox<>(marcas);
		panelFiltros.add(comboMarca);

		panelFiltros.add(new JLabel("Color:"));
		String[] colores = { "Todos", "Rojo", "Amarillo", "Negro", "Verde" };
		comboColor = new JComboBox<>(colores);
		panelFiltros.add(comboColor);

		panelFiltros.add(new JLabel("Potencia Mínima (CV):"));
		txtPotenciaMin = new JTextField("0");
		panelFiltros.add(txtPotenciaMin);

		panelFiltros.add(new JLabel("Año desde:"));
		txtAñoMin = new JTextField("2020");
		panelFiltros.add(txtAñoMin);

		panelFiltros.add(new JLabel("Presupuesto exacto:"));
		chkRecursivo = new JCheckBox("Calcular combinaciones");
		panelFiltros.add(chkRecursivo);

		add(panelFiltros, BorderLayout.CENTER);

		JPanel panelInferior = new JPanel(new GridLayout(3, 1, 5, 5));
		panelInferior.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));

		lblEstado = new JLabel("Listo para filtrar.", JLabel.CENTER);
		panelInferior.add(lblEstado);

		barraProgreso = new JProgressBar(0, 100);
		barraProgreso.setStringPainted(true);
		panelInferior.add(barraProgreso);

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
		btnLimpiar = new JButton("Limpiar");
		btnBuscar = new JButton("Buscar");
		panelBotones.add(btnLimpiar);
		panelBotones.add(btnBuscar);
		panelInferior.add(panelBotones);

		add(panelInferior, BorderLayout.SOUTH);

		btnLimpiar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				comboMarca.setSelectedIndex(0);
				comboColor.setSelectedIndex(0);
				txtPotenciaMin.setText("0");
				txtAñoMin.setText("2020");
				chkRecursivo.setSelected(false);
				barraProgreso.setValue(0);
				lblEstado.setText("Filtros reiniciados.");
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
		int añoMin;

		try {
			potenciaMin = Integer.parseInt(txtPotenciaMin.getText());
			añoMin = Integer.parseInt(txtAñoMin.getText());
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Introduce números válidos en Potencia y Año.", "Error",
					JOptionPane.ERROR_MESSAGE);
			return;
		}

		final String marcaSeleccionada = (String) comboMarca.getSelectedItem();
		final String colorSeleccionado = (String) comboColor.getSelectedItem();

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
								lblEstado.setText("Filtrando catálogo... " + progreso + "%");
							}
						});
						Thread.sleep(200);
					}

					ArrayList<Object[]> catalogo = new ArrayList<>();
					catalogo.add(new Object[] { "Ferrari", 670, "Rojo", 2021 });
					catalogo.add(new Object[] { "Lamborghini", 740, "Amarillo", 2022 });
					catalogo.add(new Object[] { "Porsche", 520, "Negro", 2020 });
					catalogo.add(new Object[] { "Aston Martin", 510, "Verde", 2023 });

					final ArrayList<Object[]> resultados = new ArrayList<>();
					for (Object[] c : catalogo) {
						String cMarca = (String) c[0];
						int cPotencia = (int) c[1];
						String cColor = (String) c[2];
						int cAño = (int) c[3];

						boolean okMarca = marcaSeleccionada.equals("Todas") || cMarca.equals(marcaSeleccionada);
						boolean okColor = colorSeleccionado.equals("Todos") || cColor.equals(colorSeleccionado);
						boolean okPotencia = cPotencia >= potenciaMin;
						boolean okAño = cAño >= añoMin;

						if (okMarca && okColor && okPotencia && okAño) {
							resultados.add(c);
						}
					}

					SwingUtilities.invokeLater(new Runnable() {
						@Override
						public void run() {
							btnBuscar.setEnabled(true);
							btnLimpiar.setEnabled(true);

							if (ventanaPrincipal != null) {
								ventanaPrincipal.actualizarTabla(resultados);
								dispose();
							}
						}
					});

				} catch (InterruptedException ex) {
					ex.printStackTrace();
				}
			}
		});

		hiloBusqueda.start();
	}

	public static void main(String[] args) {
		new VentanaFiltros(null).setVisible(true);
	}
}
