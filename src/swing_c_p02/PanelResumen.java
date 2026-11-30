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
 * Descripcion de la clase PanelResumen
 * 
 * @author Samuel Romero Aguilera
 */
public class PanelResumen extends JPanel {

	private static final long serialVersionUID = 1L;
	
	JTabbedPane pestana;
	JLabel labelNombre, labelApellidos, labelDni, labelTelefono, labelTipo, labelEntrada, labelSalida, labelNoches, labelHabitaciones, labelNinos, labelExtra, labelImporte;
	
	public PanelResumen() {
		this.setLayout(new BorderLayout(10, 0));
		this.setBackground(VentanaPrincipal.COLOR_FONDO);
		this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(VentanaPrincipal.COLOR_HEADER, 1),
				"Resumen de la reserva", TitledBorder.LEFT, TitledBorder.TOP,
				new Font("Tahoma", Font.BOLD, 13), VentanaPrincipal.COLOR_HEADER));
		pestana = new JTabbedPane();
		pestana.addTab("Clientes", crearPestanaCliente());
		pestana.addTab("Reservas", crearPestanaReserva());
		this.add(pestana, BorderLayout.CENTER);
	}
	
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
	
	private JPanel envolver(JPanel datos) {
		JPanel pestana = new JPanel(new BorderLayout());
		pestana.setBackground(Color.WHITE);
		pestana.add(datos, BorderLayout.NORTH);
		return pestana;
	}
	
	public void mostrarCliente(String nombre, String apellidos, String dni, String telefono) {
		labelNombre.setText(nombre);
		labelApellidos.setText(apellidos);
		labelDni.setText(dni);
		labelTelefono.setText(telefono);
	}
	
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

}
