/**
 * Proyecto: GestionReservasHotel_Swing
 * Autor: Samuel Romero Aguilera
 * Curso: 2ºDAM
 * Fecha 27 nov 2026
 */
package swing_c_p02;

import java.awt.Component;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.KeyEvent;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;

import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/**
 * Panel con los datos de la reserva.
 *
 * @author Samuel Romero Aguilera
 */
public class PanelDatosReserva extends JPanel implements ChangeListener {

	private static final long serialVersionUID = 1L;
	
	private static final int TARIFA_SIMPLE = 50;
	private static final int TARIFA_DOBLE = 75;
	private static final int TARIFA_SUITE = 125;
	private static final int SUPLEMENTO_NINO = 20;

	JComboBox<String> comboTipoHabitacion;
	JCheckBox checkNinos;
	JPanel panelExtraNinos;
	JSpinner spinnerEntrada, spinnerSalida, spinnerHabitaciones, spinnerEdad;
	JTextField fieldNoches, fieldExtraNinos, fieldImporte;
	GridBagConstraints gridBagConstraints;

	public PanelDatosReserva() {
		this.setLayout(new GridBagLayout());
		this.setBackground(VentanaPrincipal.COLOR_FONDO);
		this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(VentanaPrincipal.COLOR_HEADER, 1),
				"Datos de la reserva", TitledBorder.LEFT, TitledBorder.TOP,
				new Font("Tahoma", Font.BOLD, 13), VentanaPrincipal.COLOR_HEADER));
		iniciarComponentes();
	}

	private void iniciarComponentes() {
		Date hoy = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
		Date manana = Date.from(LocalDate.now().plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant());

		comboTipoHabitacion = new JComboBox<>(new String[] { "Simple", "Doble", "Suite" });

		spinnerEntrada = new JSpinner(new SpinnerDateModel(hoy, null, null, Calendar.DAY_OF_MONTH));
		spinnerEntrada.setEditor(new JSpinner.DateEditor(spinnerEntrada, "dd/MM/yyyy"));

		spinnerSalida = new JSpinner(new SpinnerDateModel(manana, null, null, Calendar.DAY_OF_MONTH));
		spinnerSalida.setEditor(new JSpinner.DateEditor(spinnerSalida, "dd/MM/yyyy"));

		fieldNoches = new JTextField("1", 5);
		fieldNoches.setEditable(false);

		spinnerHabitaciones = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));

		comboTipoHabitacion.setToolTipText("Tipo de habitación (Alt+H)");
		spinnerEntrada.setToolTipText("Fecha de entrada, no anterior a hoy (Alt+E)");
		spinnerSalida.setToolTipText("Fecha de salida, posterior a la entrada (Alt+S)");
		fieldNoches.setToolTipText("Se calcula automáticamente con las fechas");
		spinnerHabitaciones.setToolTipText("Número de habitaciones, de 1 a 50 (Alt+R)");
		
		gridBagConstraints = new GridBagConstraints();
		gridBagConstraints.insets = new Insets(5, 8, 5, 8);
		gridBagConstraints.anchor = GridBagConstraints.WEST;

		anadirFila("Tipo de habitación:", 'H', comboTipoHabitacion, 0);
		anadirFila("Fecha de entrada:", 'E', spinnerEntrada, 1);
		anadirFila("Fecha de salida:", 'S', spinnerSalida, 2);
		anadirFila("Nº de noches:", ' ', fieldNoches, 3);
		anadirFila("Nº de habitaciones:", 'R', spinnerHabitaciones, 4);
		
		GestorFechas gestorFechas = new GestorFechas();
		spinnerEntrada.addChangeListener(gestorFechas);
		spinnerSalida.addChangeListener(gestorFechas);
		
		checkNinos = new JCheckBox("¿Niños?");
		checkNinos.setMnemonic(KeyEvent.VK_O);
		checkNinos.setBackground(VentanaPrincipal.COLOR_FONDO);
		checkNinos.setToolTipText("Marcar si hay niños en la reserva (Alt+O)");
		
		gridBagConstraints.gridx = 0;
		gridBagConstraints.gridy = 5;
		gridBagConstraints.gridwidth = 2;
		gridBagConstraints.weightx = 0;
		gridBagConstraints.fill = GridBagConstraints.NONE;
		this.add(checkNinos, gridBagConstraints);

		crearPanelExtrasNinos();
		gridBagConstraints.gridy = 6;
		gridBagConstraints.weightx = 1.0;
		gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
		this.add(panelExtraNinos, gridBagConstraints);
		gridBagConstraints.gridwidth = 1;
		
		habilitarPanelExtras(false);
		checkNinos.addActionListener(e -> {
			habilitarPanelExtras(checkNinos.isSelected());
			calcularImporte();
		});
		
		fieldImporte = new JTextField();
		fieldImporte.setEditable(false);
		fieldImporte.setFont(new Font("Tahoma", Font.BOLD, 14));
		fieldImporte.setForeground(VentanaPrincipal.COLOR_HEADER);
		fieldImporte.setToolTipText("Importe calculado automáticamente");
		anadirFila("Importe de la reserva:", ' ', fieldImporte, 7);
		
		comboTipoHabitacion.addActionListener(e -> calcularImporte());
		spinnerHabitaciones.addChangeListener(e -> calcularImporte());

		calcularImporte();
		
	}


	private void anadirFila(String texto, char mnemonico, JComponent componente, int fila) {
		JLabel etiqueta = new JLabel(texto);
		if (mnemonico != ' ') {
			etiqueta.setDisplayedMnemonic(mnemonico);
			etiqueta.setLabelFor(componente);
		}

		gridBagConstraints.gridx = 0;
		gridBagConstraints.gridy = fila;
		gridBagConstraints.weightx = 0;
		gridBagConstraints.fill = GridBagConstraints.NONE;
		this.add(etiqueta, gridBagConstraints);

		gridBagConstraints.gridx = 1;
		gridBagConstraints.weightx = 1.0;
		gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
		this.add(componente, gridBagConstraints);
	}
	
	private LocalDate obtenerFecha(JSpinner spinner) {
		Date fecha = (Date) spinner.getValue();
		return fecha.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
	}
	
	private void calcularNoches() {
		LocalDate entrada = obtenerFecha(spinnerEntrada);
		LocalDate salida = obtenerFecha(spinnerSalida);

		if (entrada.isBefore(LocalDate.now()) || !salida.isAfter(entrada)) {
			fieldNoches.setText("");
		} else {
			fieldNoches.setText(String.valueOf(ChronoUnit.DAYS.between(entrada, salida)));
		}
		
		calcularImporte();
	}
	
	private int obtenerTarifa() {
		String tipo = (String) comboTipoHabitacion.getSelectedItem();
		if (tipo.equals("Simple")) {
			return TARIFA_SIMPLE;
		} else if (tipo.equals("Doble")) {
			return TARIFA_DOBLE;
		} else {
			return TARIFA_SUITE;
		}
	}

	private void calcularImporte() {
		if (fieldNoches.getText().isEmpty()) {
			fieldImporte.setText("");
			return;
		}
		int noches = Integer.parseInt(fieldNoches.getText());
		int habitaciones = (int) spinnerHabitaciones.getValue();
		int suplemento = checkNinos.isSelected() ? SUPLEMENTO_NINO : 0;

		int importe = (obtenerTarifa() * habitaciones + suplemento) * noches;
		fieldImporte.setText(importe + " €");
	}
	
	private void crearPanelExtrasNinos() {
		panelExtraNinos = new JPanel(new GridBagLayout());
		panelExtraNinos.setBackground(VentanaPrincipal.COLOR_FONDO);
		panelExtraNinos.setBorder(BorderFactory.createTitledBorder("Extras Niños"));

		JLabel labelEdad = new JLabel("Edad del niño:");
		spinnerEdad = new JSpinner(new SpinnerNumberModel(0, 0, 14, 1));
		labelEdad.setDisplayedMnemonic('L');
		labelEdad.setLabelFor(spinnerEdad);
		spinnerEdad.setToolTipText("Edad del niño, de 0 a 14 años (Alt+L)");

		JLabel labelExtra = new JLabel("Extra:");
		fieldExtraNinos = new JTextField("cuna", 15);
		fieldExtraNinos.setEditable(false);
		fieldExtraNinos.setToolTipText("Se calcula automáticamente según la edad");

		GridBagConstraints g = new GridBagConstraints();
		g.insets = new Insets(5, 8, 5, 8);
		g.anchor = GridBagConstraints.WEST;

		g.gridx = 0;
		g.gridy = 0;
		g.weightx = 0;
		g.fill = GridBagConstraints.NONE;
		panelExtraNinos.add(labelEdad, g);
		g.gridx = 1;
		g.weightx = 1;
		g.fill = GridBagConstraints.HORIZONTAL;
		panelExtraNinos.add(spinnerEdad, g);

		g.gridx = 0;
		g.gridy = 1;
		g.weightx = 0;
		g.fill = GridBagConstraints.NONE;
		panelExtraNinos.add(labelExtra, g);
		g.gridx = 1;
		g.weightx = 1;
		g.fill = GridBagConstraints.HORIZONTAL;
		panelExtraNinos.add(fieldExtraNinos, g);
		
		spinnerEdad.addChangeListener(this);
	}
	
	private void habilitarPanelExtras(boolean activo) {
		panelExtraNinos.setEnabled(activo);
		for (Component c : panelExtraNinos.getComponents()) {
			c.setEnabled(activo);
		}
	}
	
	private class GestorFechas implements ChangeListener {
		@Override
		public void stateChanged(ChangeEvent e) {
			calcularNoches();
		}
	}

	@Override
	public void stateChanged(ChangeEvent e) {
		if (e.getSource() == spinnerEdad) {
			actualizarExtra();
		}	
	}
	
	private void actualizarExtra() {
		int edad = (int) spinnerEdad.getValue();
		if (edad <= 3) {
			fieldExtraNinos.setText("cuna");
		} else if (edad <= 10) {
			fieldExtraNinos.setText("cama supletoria pequeña");
		} else {
			fieldExtraNinos.setText("cama supletoria normal");
		}
	}
	
	public String comprobarDatos() {
		StringBuilder errores = new StringBuilder();
		LocalDate entrada = obtenerFecha(spinnerEntrada);
		LocalDate salida = obtenerFecha(spinnerSalida);

		if (entrada.isBefore(LocalDate.now())) {
			errores.append("- Fecha de entrada: no puede ser anterior a hoy.\n");
		}
		if (!salida.isAfter(entrada)) {
			errores.append("- Fecha de salida: debe ser posterior a la fecha de entrada.\n");
		}
		return errores.toString();
	}
}