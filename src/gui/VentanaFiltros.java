package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class VentanaFiltros extends JFrame{
	private JComboBox<String> comboMarca;
	private JComboBox<String> comboModelo;
	private JTextField txtPrecioMax;
	private JTextField txtPotenciaMin;
	private JTextField txtAnioMin;
	private JRadioButton rbTodos;
	private JRadioButton rbDisponible;
	private JRadioButton rbReservado;
	private JCheckBox chkRecursivo;
	private JLabel lblEstado;
	private JProgressBar barraProgreso;
	private JButton btnBuscar;
	private JButton btnLimpiar;
	
	public VentanaFiltros() {
		
		//Configuracion de la ventana
		setTitle("TeVendemosUnCoche.Net - Filtros");
		setSize(450, 450);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout(10,10));
		
		//Panel central de filtros
		JPanel panelFiltros= new JPanel();
		panelFiltros.setLayout(new GridLayout(7,2,10,10));
		panelFiltros.setBorder(BorderFactory.createEmptyBorder(15,15,10,15));
		
		//Filtro marca
		panelFiltros.add(new JLabel("Marca:"));
		String[] marcas= {"Todas", "Ferrari", "Lamborghini", "Porsche", "Aston Martin"};
		comboMarca= new JComboBox<>(marcas);
		panelFiltros.add(comboMarca);
		
		//Filtro modelo
		panelFiltros.add(new JLabel("Modelo:"));
		comboModelo= new JComboBox<>(new String[] {"Todos"});
		panelFiltros.add(comboModelo);
		
		//Filtro precio max
		panelFiltros.add(new JLabel("Precio Máximo:"));
		txtPrecioMax= new JTextField("500000");
		panelFiltros.add(txtPrecioMax);
		
		//Filtro potencia minima
		panelFiltros.add(new JLabel("Potencia Minima:"));
		txtPotenciaMin= new JTextField("0");
		panelFiltros.add(txtPotenciaMin);
		
		//Filtro año
		panelFiltros.add(new JLabel("Año desde:"));
		txtAnioMin= new JTextField("2020");
		panelFiltros.add(txtAnioMin);
		
		//Filtro estado del vehiculo
		panelFiltros.add(new JLabel("Estado:"));
		JPanel panelRadios= new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
		rbTodos= new JRadioButton("Todos", true);
		rbDisponible= new JRadioButton("Disponible");
		rbReservado= new JRadioButton("Reservado");
		
		ButtonGroup grupoEstado= new ButtonGroup();
		grupoEstado.add(rbTodos);
		grupoEstado.add(rbDisponible);
		grupoEstado.add(rbReservado);
		
		panelRadios.add(rbTodos);
		panelRadios.add(rbDisponible);
		panelRadios.add(rbReservado);
		panelFiltros.add(panelRadios);
		
		//TODO: IMPLEMENTACION FUTURA DE RECURSIVIDAD
		panelFiltros.add(new JLabel("Presupuesto exacto"));
		chkRecursivo= new JCheckBox("Calcular Combinaciones");
		panelFiltros.add(chkRecursivo);
		
		add(panelFiltros, BorderLayout.CENTER);
		
		//Panel inferior con Barra de Progreso (THREADS) y Botones
		JPanel panelInferior= new JPanel();
		panelInferior.setLayout(new GridLayout(3,1,5,5));
		panelInferior.setBorder(BorderFactory.createEmptyBorder(0,15,15,15));
		
		lblEstado= new JLabel("Listo para filtrar el Catalogo.");
		panelInferior.add(lblEstado);
		
		barraProgreso= new JProgressBar(0,100);
		// barraProgreso.setStringPainted(true); //se ve el porcentaje en la barra
		panelInferior.add(barraProgreso);
		
		JPanel panelBotones= new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
		btnLimpiar= new JButton("Limpiar");
		btnBuscar= new JButton("Buscar");
		panelBotones.add(btnLimpiar);
		panelBotones.add(btnBuscar);
		panelInferior.add(panelBotones);
		
		add(panelInferior, BorderLayout.SOUTH);
		
		//====
		//EVENTOS
		//====
		
		//cambair modelos al elegir marca
		comboMarca.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				actualizarModelos();
				
			}
		});
		
		//boton limpiar
		btnLimpiar.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				limpiarCampos();
				
			}
		});
		
		//boton buscar (hilo)
		btnBuscar.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				iniciarBusqueda();
				
			}
		});
		
	}
	//====
	//METODOS
	//====
	
	//actualizar combo
	private void actualizarModelos() {
		String marcaSeleccionada= (String) comboMarca.getSelectedItem();
		comboModelo.removeAllItems();
		comboModelo.addItem("Todos");
		
		if(marcaSeleccionada.equals("Ferrari")) {
			comboModelo.addItem("Roma");
			comboModelo.addItem("296 GTB");
		}else if(marcaSeleccionada.equals("Lamborghini")) {
			comboModelo.addItem("Huracán");
			comboModelo.addItem("Urus");
		}else if(marcaSeleccionada.equals("Porsche")) {
			comboModelo.addItem("911 Turbo S");
		}else if(marcaSeleccionada.equals("Aston Martin")) {
			comboModelo.addItem("DB11");
		}
		
	}
	
	//reiniciar campos
	private void limpiarCampos() {
		comboMarca.setSelectedIndex(0);
		txtPrecioMax.setText("500000");
		txtPotenciaMin.setText("0");
		txtAnioMin.setText("2020");
		chkRecursivo.setSelected(true);
		barraProgreso.setValue(0);
		lblEstado.setText("Filtros reiniciados");
	}
	
	//busqueda con threads
	private void iniciarBusqueda() {
		double precioMax;
		int potenciaMin;
		int anioMin;
		
		try {
			precioMax= Double.parseDouble(txtPrecioMax.getText());
			potenciaMin= Integer.parseInt(txtPotenciaMin.getText());
			anioMin= Integer.parseInt(txtAnioMin.getText());
			
		}catch(NumberFormatException e){
			JOptionPane.showMessageDialog(this, "Por favor, introduce sólo numeros válidos", "Error en los datos", JOptionPane.ERROR_MESSAGE);
		return;
			
		}
		
		//recogida del resto de valores
		String marca= (String) comboMarca.getSelectedItem();
		String modelo= (String) comboModelo.getSelectedItem();
		String estado="Todos";
		if(rbDisponible.isSelected()) {
			estado="Disponible";
		}else if(rbReservado.isSelected()) {
			estado="Reservado";
		}
		
		String filtroResumen= "Marca: " + marca + " | Modelo: " + modelo + 
            "\nPrecio máx: " + precioMax + " € | Potencia mín: " + potenciaMin + " CV" +
            "\nAño desde: " + anioMin + " | Estado: " + estado;
		
		//THREAD
		Thread hiloBusqueda= new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					//simulación de busqueda de 20% en 20%
					for(int i=0;i<=100;i+=20) {
						int progreso=i;
						
						SwingUtilities.invokeLater(new Runnable() {
							@Override
							public void run() {
								barraProgreso.setValue(progreso);
								lblEstado.setText("Accedediendo a la base de datos... "+progreso+"%");
							}
						});
						//Simulamos pausa de 0,5 segundos
						Thread.sleep(500);
					}
					SwingUtilities.invokeLater(new Runnable() {
						@Override
						public void run() {
							lblEstado.setText("Búsqueda finalizada");
						}
					});
				}catch(InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		hiloBusqueda.start();
	}
	
	public static void main(String[] args) {
		VentanaFiltros v= new VentanaFiltros();
		v.setVisible(true);
	}

}
