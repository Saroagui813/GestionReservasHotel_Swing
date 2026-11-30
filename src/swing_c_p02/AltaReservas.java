/**
 * Proyecto: swing_c_p02_RomeroAguileraSamuel
 * Autor: Samuel Romero Aguilera
 * Curso: 2ºDAM
 * Fecha 26 nov 2026
 */
package swing_c_p02;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Descripcion de la clase DialogoAlta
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

	public AltaReservas(VentanaPrincipal ventanaPrincipal, boolean modal) {
		super(ventanaPrincipal, modal);
		this.setTitle("Alta Reservas");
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

		this.setSize(Toolkit.getDefaultToolkit().getScreenSize());
		this.setLocation(0, 0);
	}

	private void crearBotones() {
		botonImprimir = new JButton("Imprimir a Documento");
		botonNuevo = new JButton("Nuevo");
		botonGuardar = new JButton("Guardar");

		botonImprimir.setIcon(cargarIcono("/recursos/imprimir.png"));
		botonNuevo.setIcon(cargarIcono("/recursos/nuevo.png"));
		botonGuardar.setIcon(cargarIcono("/recursos/guardar.png"));

		botonImprimir.setMnemonic(KeyEvent.VK_P);
		botonNuevo.setMnemonic(KeyEvent.VK_V);
		botonGuardar.setMnemonic(KeyEvent.VK_G);

		botonImprimir.setToolTipText("Volcar los datos al resumen (Alt+P)");
		botonNuevo.setToolTipText("Limpiar el formulario y empezar otra reserva (Alt+V)");
		botonGuardar.setToolTipText("Guardar la reserva (Alt+G o Intro)");

		botonImprimir.addActionListener(e -> System.out.println("Imprimir: pendiente"));
		botonNuevo.addActionListener(e -> System.out.println("Nuevo: pendiente"));
		botonGuardar.addActionListener(e -> guardarRegistro());

		panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
		panelBotones.setBackground(VentanaPrincipal.COLOR_FONDO);
		panelBotones.add(botonImprimir);
		panelBotones.add(botonNuevo);
		panelBotones.add(botonGuardar);
		this.getContentPane().add(panelBotones, BorderLayout.SOUTH);

		this.getRootPane().setDefaultButton(botonGuardar);
	}

	private ImageIcon cargarIcono(String ruta) {
		return new ImageIcon(new ImageIcon(getClass().getResource(ruta))
				.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
	}

	private String comprobarTodo() {
		return panelCliente.comprobarDatos() + panelReserva.comprobarDatos();
	}

	private void mostrarErrores(String errores) {
		JOptionPane.showMessageDialog(this,	"No se puede continuar. Corrige estos datos:\n\n" + errores,
				"Datos incorrectos", JOptionPane.ERROR_MESSAGE);
	}

	private void guardarRegistro() {
		String errores = comprobarTodo();
		if (errores.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Registro Guardado", "Guardar", JOptionPane.INFORMATION_MESSAGE);
		} else {
			mostrarErrores(errores);
		}
	}
}

