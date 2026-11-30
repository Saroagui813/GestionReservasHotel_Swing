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

	public PanelImagenes() {
		this.setLayout(new BorderLayout(10, 0));
		this.setBackground(VentanaPrincipal.COLOR_FONDO);
		this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(VentanaPrincipal.COLOR_HEADER, 1),
				"Nuestras habitaciones ", TitledBorder.LEFT, TitledBorder.TOP,
				new Font("Tahoma", Font.BOLD, 13), VentanaPrincipal.COLOR_HEADER));
		iniciarComponentes();
	}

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
		botonAnterior.setMnemonic(KeyEvent.VK_U);
		botonSiguiente.setMnemonic(KeyEvent.VK_I);
		botonAnterior.setToolTipText("Mostrar la habitación anterior (Alt+U)");
		botonSiguiente.setToolTipText("Mostrar la habitación siguiente (Alt+I)");

		botonAnterior.addActionListener(e -> {
			indice = (indice + imagenes.length - 1) % imagenes.length;
			mostrarImagen();
		});
		botonSiguiente.addActionListener(e -> {
			indice = (indice + 1) % imagenes.length;
			mostrarImagen();
		});

		this.add(botonAnterior, BorderLayout.WEST);
		this.add(labelImagen, BorderLayout.CENTER);
		this.add(botonSiguiente, BorderLayout.EAST);
		this.add(labelTitulo, BorderLayout.SOUTH);

		mostrarImagen();
	}

	private void mostrarImagen() {
		labelImagen.setIcon(imagenes[indice]);
		labelTitulo.setText("Habitación " + titulos[indice] + " (" + (indice + 1) + "/" + imagenes.length + ")");
	}
}
