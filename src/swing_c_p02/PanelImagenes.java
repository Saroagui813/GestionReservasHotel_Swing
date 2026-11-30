/**
 * Proyecto: GestionReservasHotel_Swing
 * Autor: Samuel Romero Aguilera
 * Curso: 2ºDAM
 * Fecha 27 nov 2026
 */
package swing_c_p02;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.KeyEvent;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;

/**
 * Panel con un carrusel de imágenes de los tipos de habitación.
 * Los botones Anterior y Siguiente recorren las imágenes de forma circular.
 *
 * @author Samuel Romero Aguilera
 */
public class PanelImagenes extends JPanel {

	private static final long serialVersionUID = 1L;

	String[] titulos = { "Simple", "Doble", "Suite" };
	ImageIcon[] imagenes;
	int indice = 0;

	JLabel labelImagen, labelTitulo;
	JButton botonAnterior, botonSiguiente;

	/**
	 * Crea el panel con borde titulado y el carrusel.
	 */
	public PanelImagenes() {
		this.setLayout(new BorderLayout(10, 0));
		this.setBackground(VentanaPrincipal.COLOR_FONDO);
		this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(VentanaPrincipal.COLOR_HEADER, 1),
				"Nuestras habitaciones", TitledBorder.LEFT, TitledBorder.TOP,
				new Font("Tahoma", Font.BOLD, 13), VentanaPrincipal.COLOR_HEADER));
		iniciarComponentes();
	}

	/**
	 * Carga las imágenes, crea los botones con sus eventos y coloca todo en el panel.
	 */
	private void iniciarComponentes() {
		imagenes = new ImageIcon[] {
				new ImageIcon(getClass().getResource("/recursos/habitacion_simple.png")),
				new ImageIcon(getClass().getResource("/recursos/habitacion_doble.png")),
				new ImageIcon(getClass().getResource("/recursos/habitacion_suite.png"))
		};

		labelImagen = new JLabel(imagenes[indice], SwingConstants.CENTER);
		labelTitulo = new JLabel("", SwingConstants.CENTER);
		labelTitulo.setFont(new Font("Tahoma", Font.BOLD, 14));
		labelTitulo.setForeground(VentanaPrincipal.COLOR_HEADER);

		botonAnterior = new JButton("< Anterior");
		botonSiguiente = new JButton("Siguiente >");
		botonAnterior.setMnemonic(KeyEvent.VK_I);
		botonSiguiente.setMnemonic(KeyEvent.VK_U);
		botonAnterior.setToolTipText("Mostrar la habitación anterior (Alt+I)");
		botonSiguiente.setToolTipText("Mostrar la habitación siguiente (Alt+U)");

		botonAnterior.addActionListener(e -> {
			indice = (indice + imagenes.length - 1) % imagenes.length;
			mostrarImagen();
		});
		botonSiguiente.addActionListener(e -> {
			indice = (indice + 1) % imagenes.length;
			mostrarImagen();
		});

		labelImagen.setHorizontalAlignment(SwingConstants.CENTER);
		labelTitulo.setHorizontalAlignment(SwingConstants.CENTER);

		JPanel panelControles = new JPanel(new BorderLayout(10, 0));
		panelControles.setOpaque(false);
		panelControles.add(botonAnterior, BorderLayout.WEST);
		panelControles.add(labelTitulo, BorderLayout.CENTER);
		panelControles.add(botonSiguiente, BorderLayout.EAST);

		add(labelImagen, BorderLayout.CENTER);
		add(panelControles, BorderLayout.SOUTH);

		mostrarImagen();
	}

	/**
	 * Muestra la imagen del índice actual y actualiza el título con su posición (por ejemplo, 2/3).
	 */
	private void mostrarImagen() {
		labelImagen.setIcon(imagenes[indice]);
		labelTitulo.setText("Habitación " + titulos[indice] + " (" + (indice + 1) + "/" + imagenes.length + ")");
	}
	
	/**
	 * Vuelve a la primera imagen del carrusel.
	 */
	public void reiniciar() {
		indice = 0;
		mostrarImagen();
	}
}
