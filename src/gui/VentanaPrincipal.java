package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import domain.Usuario;
import domain.Coche;
import domain.GestorCompras;

public class VentanaPrincipal extends JFrame {
	private static final long serialVersionUID = 1L;

	private JTable tablaCoches;
	private DefaultTableModel modeloTabla;
	private JButton btnFiltros;
	private JButton btnComprar;
	private JButton btnAdmin;
	private JButton btnCerrarSesion;
	private JButton btnFavorito;

	 public VentanaPrincipal(Usuario usuario) {
		setTitle("Catálogo Principal");
		setSize(700, 400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout(10, 10));

		String[] columnas = { "Marca", "Potencia (CV)", "Color", "Año" };
		modeloTabla = new DefaultTableModel(columnas, 0);

		modeloTabla.addRow(new Object[] { "Ferrari", 670, "Rojo", 2021 });
		modeloTabla.addRow(new Object[] { "Lamborghini", 740, "Amarillo", 2022 });
		modeloTabla.addRow(new Object[] { "Porsche", 520, "Negro", 2020 });
		modeloTabla.addRow(new Object[] { "Aston Martin", 510, "Verde", 2023 });

		tablaCoches = new JTable(modeloTabla);
		JScrollPane scroll = new JScrollPane(tablaCoches);
		add(scroll, BorderLayout.CENTER);

		JPanel panelBotones = new JPanel(new FlowLayout());

		btnFiltros = new JButton("Filtrar");
		btnComprar = new JButton("Comprar Coche");
		btnAdmin = new JButton("Panel Admin");
		btnCerrarSesion = new JButton("Cerrar Sesión");
		btnFavorito = new JButton("Favorito");

		panelBotones.add(btnFiltros);
		panelBotones.add(btnComprar);
		panelBotones.add(btnAdmin);
		panelBotones.add(btnCerrarSesion);
		panelBotones.add(btnFavorito);

		add(panelBotones, BorderLayout.SOUTH);

		if (!usuario.rol.equals("ADMIN")) {
			btnAdmin.setVisible(false);
		}

		btnFiltros.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaFiltros vf = new VentanaFiltros(VentanaPrincipal.this);
				vf.setVisible(true);
			}
		});

		btnComprar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int fila = tablaCoches.getSelectedRow();
				if (fila == -1) {
					JOptionPane.showMessageDialog(VentanaPrincipal.this, "Selecciona un coche");
					return;
				}
				VentanaPago vp = new VentanaPago(usuario, cocheSeleccionado(fila));
				vp.setTitle("Pago - " + modeloTabla.getValueAt(fila, 0));
				vp.setVisible(true);
			}
		});

		btnFavorito.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int fila = tablaCoches.getSelectedRow();
				if (fila == -1) {
					JOptionPane.showMessageDialog(VentanaPrincipal.this, "Selecciona un coche");
					return;
				}
				GestorCompras.anadirFavorito(usuario.usuario, cocheSeleccionado(fila));
				JOptionPane.showMessageDialog(VentanaPrincipal.this, "Añadido a favoritos");
			}
		});
		
		btnAdmin.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaAdmin va = new VentanaAdmin(null);
				va.setVisible(true);
			}
		});

		btnCerrarSesion.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaLogin vl = new VentanaLogin();
				vl.setVisible(true);
				dispose();
			}
		});
	}
	 //metodo para llamar a la ventana de los filtros para actualizar la tabla
	 public void actualizarTabla(ArrayList<Object[]> cochesFiltrados) {
		 modeloTabla.setRowCount(0);
		 for(Object[] coche:cochesFiltrados) {
			 modeloTabla.addRow(coche);
		 }
		 
	 }
	 private Coche cocheSeleccionado(int fila) {
			String marca = (String) modeloTabla.getValueAt(fila, 0);
			int cv = (int) modeloTabla.getValueAt(fila, 1);
			String color = (String) modeloTabla.getValueAt(fila, 2);
			int anio = (int) modeloTabla.getValueAt(fila, 3);
			return new Coche(marca, cv, color, anio);
		}
}