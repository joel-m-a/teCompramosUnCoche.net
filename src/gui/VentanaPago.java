package gui;

import java.awt.*;
import javax.swing.*;
import domain.Coche;
import domain.GestorCompras;
import domain.Usuario;

public class VentanaPago extends JFrame {
	private static final long serialVersionUID = 1L;

	private JComboBox<String> comboMetodo;
	private JTextField txtTitular;
	private JTextField txtTarjeta;
	private JTextField txtCvv;
	private JButton btnPagar;
	private JButton btnCancelar;
	private JLabel lblEstado;
	private JProgressBar barra;
	private Thread hiloPago;
	private Usuario usuario;
	private Coche coche;

	public VentanaPago(Usuario usuario, Coche coche) {
		this.usuario = usuario;
		this.coche = coche;
		setTitle("Pago");
		setSize(400, 300);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new GridLayout(6, 2, 10, 10));

		add(new JLabel("Método de pago:"));
		String metodos[] = { "Tarjeta", "Transferencia" };
		comboMetodo = new JComboBox<String>(metodos);
		add(comboMetodo);

		add(new JLabel("Titular:"));
		txtTitular = new JTextField();
		add(txtTitular);

		add(new JLabel("Nº de tarjeta:"));
		txtTarjeta = new JTextField();
		add(txtTarjeta);

		add(new JLabel("CVV:"));
		txtCvv = new JTextField();
		add(txtCvv);

		// estado de la simulación
		lblEstado = new JLabel("");
		barra = new JProgressBar(0, 100);
		add(lblEstado);
		add(barra);

		btnCancelar = new JButton("Cancelar");
		btnPagar = new JButton("Pagar");
		add(btnCancelar);
		add(btnPagar);

		btnCancelar.addActionListener(e -> dispose());

		btnPagar.addActionListener(e -> {
			if (txtTitular.getText().equals("")) {
				JOptionPane.showMessageDialog(this, "Escribe el titular");
			} else if (comboMetodo.getSelectedItem().equals("Tarjeta") && txtTarjeta.getText().length() != 16) {
				JOptionPane.showMessageDialog(this, "La tarjeta tiene que tener 16 números");
			} else if (comboMetodo.getSelectedItem().equals("Tarjeta") && txtCvv.getText().length() != 3) {
				JOptionPane.showMessageDialog(this, "El CVV tiene que tener 3 números");
			} else {
				btnPagar.setEnabled(false);
				hiloPago = new Thread(() -> simularCompra());
				hiloPago.start();
			}
		});
	}

	private void simularCompra() {
		try {
			paso("Reservando coche...", 33);
			paso("Procesando pago...", 66);
			paso("Confirmando compra...", 100);

			GestorCompras.guardarCompra(usuario.usuario, coche);

			SwingUtilities.invokeLater(() -> {
				if (isDisplayable()) {
					JOptionPane.showMessageDialog(this, "Pago realizado");
					dispose();
				}
			});
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt(); // compra cancelada
		}
	}

	private void paso(String texto, int progreso) throws InterruptedException {
		SwingUtilities.invokeLater(() -> lblEstado.setText(texto));
		Thread.sleep(1500);
		SwingUtilities.invokeLater(() -> barra.setValue(progreso));
	}

	@Override
	public void dispose() {
		if (hiloPago != null) {
			hiloPago.interrupt();
		}
		super.dispose();
	}

	
}
