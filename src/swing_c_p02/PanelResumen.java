/**
 * Proyecto: GestionReservasHotel_Swing
 * Autor: Samuel Romero Aguilera
 * Curso: 2ºDAM
 * Fecha 28 nov 2026
 */
package swing_c_p02;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.border.TitledBorder;

/**
 * Panel de resumen con dos pestañas (Cliente y Reserva) que muestran
 * los datos introducidos cuando se pulsa "Imprimir a Documento".
 *
 * @author Samuel Romero Aguilera
 */
public class PanelResumen extends JPanel {

	private static final long serialVersionUID = 1L;
	
	JTabbedPane pestana;
	JLabel labelNombre, labelApellidos, labelDni, labelTelefono, labelTipo, labelEntrada, labelSalida, labelNoches, labelHabitaciones, labelNinos, labelExtra, labelImporte;
	
	/** Crea el panel con borde titulado y las dos pestañas, con todos los datos en blanco ("-"). */
	public PanelResumen() {
		this.setLayout(new BorderLayout(10, 0));
		this.setBackground(VentanaPrincipal.COLOR_FONDO);
		this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(VentanaPrincipal.COLOR_HEADER, 1),
				"Resumen de la reserva", TitledBorder.LEFT, TitledBorder.TOP,
				new Font("Tahoma", Font.BOLD, 13), VentanaPrincipal.COLOR_HEADER));
		pestana = new JTabbedPane();
		pestana.addTab("Cliente", crearPestanaCliente());
		pestana.addTab("Reserva", crearPestanaReserva());
		this.add(pestana, BorderLayout.CENTER);
		limpiar();
	}
	
	/**
	 * Crea la pestaña con los datos del cliente.
	 *
	 * @return panel de la pestaña Cliente
	 */
	private JPanel crearPestanaCliente() {
		labelNombre = new JLabel();
		labelApellidos = new JLabel();
		labelDni = new JLabel();
		labelTelefono = new JLabel();

		JPanel datos = new JPanel(new GridBagLayout());
		datos.setBackground(Color.WHITE);
		anadirFila(datos, "Nombre:", labelNombre, 0);
		anadirFila(datos, "Apellidos:", labelApellidos, 1);
		anadirFila(datos, "DNI:", labelDni, 2);
		anadirFila(datos, "Teléfono:", labelTelefono, 3);
		
		return envolver(datos);
	}
	
	/**
	 * Crea la pestaña con los datos de la reserva.
	 *
	 * @return panel de la pestaña Reserva
	 */
	private JPanel crearPestanaReserva() {
		labelTipo = new JLabel();
		labelEntrada = new JLabel();
		labelSalida = new JLabel();
		labelNoches = new JLabel();
		labelHabitaciones = new JLabel();
		labelNinos = new JLabel();
		labelExtra = new JLabel();
		labelImporte = new JLabel();
		labelImporte.setFont(new Font("Tahoma", Font.BOLD, 14));
		labelImporte.setForeground(VentanaPrincipal.COLOR_HEADER);
		
		JPanel datos = new JPanel(new GridBagLayout());
		datos.setBackground(Color.WHITE);
		anadirFila(datos, "Tipo de habitación:", labelTipo, 0);
		anadirFila(datos, "Fecha de entrada:", labelEntrada, 1);
		anadirFila(datos, "Fecha de salida:", labelSalida, 2);
		anadirFila(datos, "Nº de noches:", labelNoches, 3);
		anadirFila(datos, "Nº de habitaciones:", labelHabitaciones, 4);
		anadirFila(datos, "¿Niños?:", labelNinos, 5);
		anadirFila(datos, "Extra:", labelExtra, 6);
		anadirFila(datos, "Importe de la reserva:", labelImporte, 7);
		
		return envolver(datos);
	}
	
	/**
	 * Añade una fila con un título en negrita y la etiqueta donde se mostrará el dato.
	 *
	 * @param datos       panel donde se añade la fila
	 * @param nombreLabel texto del título de la fila
	 * @param label       etiqueta que mostrará el valor
	 * @param fila        número de fila dentro del GridBagLayout
	 */
	private void anadirFila(JPanel datos, String nombreLabel, JLabel label, int fila) {
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(6, 12, 6, 12);
		gbc.anchor = GridBagConstraints.WEST;

		JLabel etiqueta = new JLabel(nombreLabel);
		etiqueta.setFont(new Font("Tahoma", Font.BOLD, 13));

		gbc.gridx = 0;
		gbc.gridy = fila;
		datos.add(etiqueta, gbc);

		gbc.gridx = 1;
		gbc.weightx = 1;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		datos.add(label, gbc);
	}
	
	/**
	 * Coloca los datos en la parte superior de la pestaña, para que no se centren en vertical.
	 *
	 * @param datos panel con las filas de datos
	 * @return panel contenedor con fondo blanco
	 */
	private JPanel envolver(JPanel datos) {
		JPanel contenedor = new JPanel(new BorderLayout());
		contenedor.setBackground(Color.WHITE);
		contenedor.add(datos, BorderLayout.NORTH);
		return contenedor;
	}
	
	/**
	 * Muestra los datos del cliente en su pestaña.
	 *
	 * @param nombre    nombre del cliente
	 * @param apellidos apellidos del cliente
	 * @param dni       DNI del cliente
	 * @param telefono  teléfono del cliente
	 */
	public void mostrarCliente(String nombre, String apellidos, String dni, String telefono) {
		labelNombre.setText(nombre);
		labelApellidos.setText(apellidos);
		labelDni.setText(dni);
		labelTelefono.setText(telefono);
	}
	
	/**
	 * Muestra los datos de la reserva en su pestaña.
	 *
	 * @param tipo         tipo de habitación
	 * @param entrada      fecha de entrada
	 * @param salida       fecha de salida
	 * @param noches       número de noches
	 * @param habitaciones número de habitaciones
	 * @param ninos        "Sí" o "No"
	 * @param extra        extra según la edad del niño, o "-"
	 * @param importe      importe total
	 */
	public void mostrarReserva(String tipo, String entrada, String salida, String noches,
			String habitaciones, String ninos, String extra, String importe) {
		labelTipo.setText(tipo);
		labelEntrada.setText(entrada);
		labelSalida.setText(salida);
		labelNoches.setText(noches);
		labelHabitaciones.setText(habitaciones);
		labelNinos.setText(ninos);
		labelExtra.setText(extra);
		labelImporte.setText(importe);
	}

	/** Pone un guion en todos los datos de las dos pestañas. */
	public void limpiar() {
		labelNombre.setText("-");
		labelApellidos.setText("-");
		labelDni.setText("-");
		labelTelefono.setText("-");
		
		labelTipo.setText("-");
		labelEntrada.setText("-");
		labelSalida.setText("-");
		labelNoches.setText("-");
		labelHabitaciones.setText("-");
		labelNinos.setText("-");
		labelExtra.setText("-");
		labelImporte.setText("-");
	}

}
