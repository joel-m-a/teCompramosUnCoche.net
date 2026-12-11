package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

import db.BaseDatos;
import domain.Coche;
import domain.Usuario;

public class VentanaFichaCoche extends JFrame {
	private static final long serialVersionUID = 1L;

	private Coche coche;
	private Usuario usuario;

	private JLabel lblFotoPrincipal;
	private JLabel lblTitulo;
	private JLabel lblPrecio;
	private JLabel lblAnio;
	private JLabel lblPotencia;
	private JLabel lblColor;
	private JLabel lblEstado;
	private JProgressBar barra;
	private JButton btnCarrito;
	private JButton btnComprar;
	private Thread hiloCompra;

	public VentanaFichaCoche(Coche coche, Usuario usuario) {
		this.coche = coche;
		this.usuario = usuario;

		setTitle("Ficha - " + coche.getMarca());
		setSize(750, 430);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);

		JPanel panelPrincipal = new JPanel(new BorderLayout(20, 10));
		panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
		setContentPane(panelPrincipal);

		// PANEL IZQUIERDO

		JPanel panelIzquierdo = new JPanel(new BorderLayout(0, 10));
		panelIzquierdo.setPreferredSize(new Dimension(400, 380));

		lblFotoPrincipal = new JLabel("Foto: " + coche.getMarca() + " (" + coche.getColor() + ")", SwingConstants.CENTER);
		lblFotoPrincipal.setOpaque(true);
		lblFotoPrincipal.setBackground(new Color(240, 240, 240));
		lblFotoPrincipal.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		panelIzquierdo.add(lblFotoPrincipal, BorderLayout.CENTER);

		//Panel inferior con otros colores del mismo modelo
		JPanel panelColores = new JPanel();
		panelColores.setPreferredSize(new Dimension(400, 90));

		ArrayList<Coche> disponibles = BaseDatos.obtenerCochesPorModelo(coche.getMarca());

		if (disponibles.size() <= 1) {
			panelColores.setLayout(new GridLayout(1, 1));
			JLabel lblSinMas = new JLabel("No hay más colores disponibles", SwingConstants.CENTER);
			lblSinMas.setBorder(BorderFactory.createLineBorder(Color.GRAY));
			panelColores.add(lblSinMas);
		} else {
			panelColores.setLayout(new GridLayout(1, 3, 10, 0));
			int limite = Math.min(disponibles.size(), 3);

			for (int i = 0; i < limite; i++) {
				Coche c = disponibles.get(i);
				JLabel lblMini = new JLabel("Color: " + c.getColor(), SwingConstants.CENTER);
				lblMini.setOpaque(true);
				lblMini.setBackground(new Color(240, 240, 240));
				lblMini.setBorder(BorderFactory.createLineBorder(Color.GRAY));

				lblMini.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						cambiarCocheSeleccionado(c);
					}
				});

				panelColores.add(lblMini);
			}
		}

		panelIzquierdo.add(panelColores, BorderLayout.SOUTH);
		panelPrincipal.add(panelIzquierdo, BorderLayout.CENTER);

		
		// PANEL DERECHO: Datos + Botones + Barra
		
		JPanel panelDerecho = new JPanel(new BorderLayout(0, 15));
		panelDerecho.setPreferredSize(new Dimension(280, 380));

		JPanel panelDatos = new JPanel(new GridLayout(6, 1, 5, 5));

		lblTitulo = new JLabel(coche.getMarca());
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));

		lblPrecio = new JLabel(coche.getPrecio() + " €");
		lblPrecio.setFont(new Font("Arial", Font.BOLD, 18));
		lblPrecio.setForeground(new Color(30, 90, 170));

		lblAnio = new JLabel("Año: " + coche.getAnio());
		lblPotencia = new JLabel("Potencia: " + coche.getCv() + " CV");
		lblColor = new JLabel("Color: " + coche.getColor());

		JLabel lblDisponible = new JLabel("Estado: Disponible");
		lblDisponible.setForeground(new Color(0, 130, 0));

		panelDatos.add(lblTitulo);
		panelDatos.add(lblPrecio);
		panelDatos.add(lblAnio);
		panelDatos.add(lblPotencia);
		panelDatos.add(lblColor);
		panelDatos.add(lblDisponible);

		panelDerecho.add(panelDatos, BorderLayout.NORTH);

		JPanel panelAcciones = new JPanel(new GridLayout(4, 1, 5, 5));

		btnCarrito = new JButton("Añadir al carrito");
		btnComprar = new JButton("Comprar ahora");
		lblEstado = new JLabel("");
		barra = new JProgressBar(0, 100);

		panelAcciones.add(btnCarrito);
		panelAcciones.add(btnComprar);
		panelAcciones.add(lblEstado);
		panelAcciones.add(barra);

		panelDerecho.add(panelAcciones, BorderLayout.SOUTH);
		panelPrincipal.add(panelDerecho, BorderLayout.EAST);

		//Eventos
		btnCarrito.addActionListener(e -> {
			JOptionPane.showMessageDialog(this, coche.getMarca() + " añadido al carrito");
		});

		btnComprar.addActionListener(e -> {
			if (usuario == null) {
				JOptionPane.showMessageDialog(this, "Inicia sesión para comprar");
				return;
			}
			btnComprar.setEnabled(false);
			hiloCompra = new Thread(() -> procesarCompra());
			hiloCompra.start();
		});
	}

	private void cambiarCocheSeleccionado(Coche nuevoCoche) {
		this.coche = nuevoCoche;
		lblFotoPrincipal.setText("Foto: " + nuevoCoche.getMarca() + " (" + nuevoCoche.getColor() + ")");
		lblTitulo.setText(nuevoCoche.getMarca());
		lblPrecio.setText(nuevoCoche.getPrecio() + " €");
		lblAnio.setText("Año: " + nuevoCoche.getAnio());
		lblPotencia.setText("Potencia: " + nuevoCoche.getCv() + " CV");
		lblColor.setText("Color: " + nuevoCoche.getColor());
	}

	private void procesarCompra() {
		try {
			paso("Comprobando disponibilidad...", 50);
			paso("Preparando pago...", 100);

			SwingUtilities.invokeLater(() -> {
				if (isDisplayable()) {
					VentanaPago vp = new VentanaPago(usuario, coche);
					vp.setVisible(true);
					dispose();
				}
			});
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	private void paso(String texto, int progreso) throws InterruptedException {
		SwingUtilities.invokeLater(() -> lblEstado.setText(texto));
		Thread.sleep(1000);
		SwingUtilities.invokeLater(() -> barra.setValue(progreso));
	}

	@Override
	public void dispose() {
		if (hiloCompra != null) {
			hiloCompra.interrupt();
		}
		super.dispose();
	}
}
