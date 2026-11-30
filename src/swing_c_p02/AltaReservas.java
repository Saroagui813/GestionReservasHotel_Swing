/**
 * Proyecto: swing_c_p02_RomeroAguileraSamuel
 * Autor: Samuel Romero Aguilera
 * Curso: 2ºDAM
 * Fecha 26 nov 2026
 */
package swing_c_p02;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Diálogo modal de alta de reservas.
 * Reúne los paneles de datos del cliente, datos de la reserva, imágenes
 * de las habitaciones y resumen, además de los botones de acción.
 *
 * @author Samuel Romero Aguilera
 */
public class AltaReservas extends JDialog {

	private static final long serialVersionUID = 1L;

	PanelDatosCliente panelCliente;
	PanelDatosReserva panelReserva;
	PanelImagenes panelImagenes;
	PanelResumen panelResumen;

	JPanel panelBotones;
	JButton botonImprimir, botonNuevo, botonGuardar;

	/**
	 * Crea el diálogo a pantalla completa con la cabecera, los cuatro paneles y los botones.
	 *
	 * @param ventanaPrincipal ventana propietaria del diálogo
	 * @param modal            true si el diálogo bloquea la ventana principal
	 */
	
	public AltaReservas(VentanaPrincipal ventanaPrincipal, boolean modal) {
		super(ventanaPrincipal, modal);
		this.setTitle("Alta Reservas");
		this.setIconImage(new ImageIcon(getClass().getResource("/recursos/icono.png")).getImage());
		this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		this.getContentPane().setBackground(VentanaPrincipal.COLOR_FONDO);
		this.getContentPane().add(new PanelCabecera(), BorderLayout.NORTH);

		panelCliente = new PanelDatosCliente();
		panelReserva = new PanelDatosReserva();
		panelImagenes = new PanelImagenes();
		panelResumen = new PanelResumen();

		JPanel panelCentro = new JPanel(new GridLayout(2, 2, 10, 10));
		panelCentro.setOpaque(false);
		panelCentro.add(panelCliente);
		panelCentro.add(panelReserva);
		panelCentro.add(panelImagenes);
		panelCentro.add(panelResumen);
		this.getContentPane().add(panelCentro, BorderLayout.CENTER);

		crearBotones();
		this.setMinimumSize(new Dimension(1200, 900));
		this.setSize(Toolkit.getDefaultToolkit().getScreenSize());
		setLocationRelativeTo(null);
	}

	/**
	 * Crea los botones Imprimir, Nuevo y Guardar con sus iconos, atajos y eventos.
	 */
	private void crearBotones() {
		botonImprimir = new JButton("Imprimir a Documento");
		botonNuevo = new JButton("Nuevo");
		botonGuardar = new JButton("Guardar");

		botonImprimir.setBackground(Color.cyan);
		botonNuevo.setBackground(Color.white);
		botonGuardar.setBackground(Color.green);
		
		botonImprimir.setBorder(BorderFactory.createLineBorder(Color.gray, 1));
		botonNuevo.setBorder(BorderFactory.createLineBorder(Color.gray, 1));
		botonGuardar.setBorder(BorderFactory.createLineBorder(Color.gray, 1));
		
		botonImprimir.setIcon(cargarIcono("/recursos/imprimir.png"));
		botonNuevo.setIcon(cargarIcono("/recursos/nuevo.png"));
		botonGuardar.setIcon(cargarIcono("/recursos/guardar.png"));

		botonImprimir.setMnemonic(KeyEvent.VK_P);
		botonNuevo.setMnemonic(KeyEvent.VK_V);
		botonGuardar.setMnemonic(KeyEvent.VK_G);

		botonImprimir.setToolTipText("Volcar los datos al resumen (Alt+P)");
		botonNuevo.setToolTipText("Limpiar el formulario y empezar otra reserva (Alt+V)");
		botonGuardar.setToolTipText("Guardar la reserva (Alt+G o Intro)");

		botonImprimir.addActionListener(e -> imprimirADocumento());
		botonNuevo.addActionListener(e -> nuevoRegistro());
		botonGuardar.addActionListener(e -> guardarRegistro());

		panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
		panelBotones.setBackground(VentanaPrincipal.COLOR_FONDO);
		panelBotones.add(botonImprimir);
		panelBotones.add(botonNuevo);
		panelBotones.add(botonGuardar);
		this.getContentPane().add(panelBotones, BorderLayout.SOUTH);

		this.getRootPane().setDefaultButton(botonGuardar);
	}

	/**
	 * Carga una imagen de los recursos y la escala a 20x20 para usarla como icono de botón.
	 *
	 * @param ruta ruta del recurso dentro del proyecto (por ejemplo "/recursos/guardar.png")
	 * @return icono escalado
	 */
	private ImageIcon cargarIcono(String ruta) {
		return new ImageIcon(new ImageIcon(getClass().getResource(ruta))
				.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
	}

	/**
	 * Valida los datos del cliente y de la reserva.
	 *
	 * @return mensajes de error de todos los datos incorrectos, o cadena vacía si todo es válido
	 */
	private String comprobarTodo() {
		return panelCliente.comprobarDatos() + panelReserva.comprobarDatos();
	}

	/**
	 * Muestra un cuadro de error con los datos incorrectos.
	 *
	 * @param errores texto con los mensajes de error a mostrar
	 */
	private void mostrarErrores(String errores) {
		JOptionPane.showMessageDialog(this,	"No se puede continuar. Corrige estos datos:\n\n" + errores,
				"Datos incorrectos", JOptionPane.ERROR_MESSAGE);
	}

	/**
	 * Valida los datos y, si son correctos, informa de que el registro se ha guardado.
	 */
	private void guardarRegistro() {
		String errores = comprobarTodo();
		if (errores.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Registro Guardado", "Guardar", JOptionPane.INFORMATION_MESSAGE);
		} else {
			mostrarErrores(errores);
		}
	}
	
	/**
	 * Valida los datos y, si son correctos, los vuelca en las pestañas del resumen.
	 */
	private void imprimirADocumento() {
		String errores = comprobarTodo();
		if (!errores.isEmpty()) {
			mostrarErrores(errores);
			return;
		}

		panelResumen.mostrarCliente(
				panelCliente.getNombre(),
				panelCliente.getApellidos(),
				panelCliente.getDni(),
				panelCliente.getTelefono());

		panelResumen.mostrarReserva(
				panelReserva.getTipo(),
				panelReserva.getEntrada(),
				panelReserva.getSalida(),
				panelReserva.getNoches(),
				panelReserva.getHabitaciones(),
				panelReserva.getNinos(),
				panelReserva.getExtra(),
				panelReserva.getImporte());
	}
	
	/**
	 * Devuelve todo el formulario a su estado inicial y pone el foco en el nombre.
	 */
	private void nuevoRegistro() {
		panelCliente.limpiar();
		panelReserva.limpiar();
		panelImagenes.reiniciar();
		panelResumen.limpiar();
		panelCliente.ponerFocoEnNombre();
	}
}

