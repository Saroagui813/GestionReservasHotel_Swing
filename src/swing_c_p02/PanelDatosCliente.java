/**
 * Proyecto: swing_c_p02_RomeroAguileraSamuel
 * Autor: Samuel Romero Aguilera
 * Curso: 2ºDAM
 * Fecha 26 nov 2026
 */
package swing_c_p02;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

/**
 * Panel con los datos personales del cliente (nombre, apellidos, DNI y teléfono).
 * Valida cada campo al perder el foco y ofrece métodos para comprobar, leer y limpiar los datos.
 *
 * @author Samuel Romero Aguilera
 */
public class PanelDatosCliente extends JPanel {
	
	private static final long serialVersionUID = 1L;
	
	private static final Color COLOR_VALIDO = new Color(0, 140, 0);
	private static final Color COLOR_ERROR = new Color(200, 0, 0);
	
	JLabel labelNombre, labelApellidos, labelDni, labelTelefono;
	JTextField fieldNombre, fieldApellidos, fieldDni, fieldTelefono;
	GridBagConstraints gridBagConstraints;
	Border bordeOriginal;
	
	/** Crea el panel con borde titulado y sus componentes. */
	public PanelDatosCliente() {
		this.setLayout(new GridBagLayout());
		this.setBackground(VentanaPrincipal.COLOR_FONDO);
		this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(VentanaPrincipal.COLOR_HEADER, 1),
				"Datos del cliente", TitledBorder.LEFT, TitledBorder.TOP,
				new Font("Tahoma", Font.BOLD, 13), VentanaPrincipal.COLOR_HEADER));
		iniciarComponentes();
	}

	/** Crea las etiquetas y campos, asigna mnemónicos y tooltips, los coloca y activa la validación. */
	private void iniciarComponentes() {
		labelNombre = new JLabel("Nombre: ");
		labelApellidos = new JLabel("Apellidos: ");
		labelDni = new JLabel("Dni: ");
		labelTelefono = new JLabel("Telefono: ");
		
		fieldNombre = new JTextField(20);
		fieldApellidos = new JTextField(20);
		fieldDni = new JTextField(20);
		fieldTelefono = new JTextField(20);
		
		bordeOriginal = fieldNombre.getBorder();
		
		labelNombre.setDisplayedMnemonic('N');
		labelNombre.setLabelFor(fieldNombre);
		fieldNombre.setToolTipText("Nombre del cliente (Alt+N)");

		labelApellidos.setDisplayedMnemonic('A');
		labelApellidos.setLabelFor(fieldApellidos);
		fieldApellidos.setToolTipText("Apellidos del cliente (Alt+A)");

		labelDni.setDisplayedMnemonic('D');
		labelDni.setLabelFor(fieldDni);
		fieldDni.setToolTipText("8 dígitos y una letra, por ejemplo 12345678A (Alt+D)");

		labelTelefono.setDisplayedMnemonic('T');
		labelTelefono.setLabelFor(fieldTelefono);
		fieldTelefono.setToolTipText("9 dígitos, por ejemplo 612345678 (Alt+T)");
		
		gridBagConstraints = new GridBagConstraints();
		gridBagConstraints.insets = new Insets(5, 8, 5, 8);
		gridBagConstraints.anchor = GridBagConstraints.WEST;
		
		anadirFila(labelNombre, fieldNombre, 0);
		anadirFila(labelApellidos, fieldApellidos, 1);
		anadirFila(labelDni, fieldDni, 2);
		anadirFila(labelTelefono, fieldTelefono, 3);
		
		validarAlPerderFoco(fieldNombre, ".+");
		validarAlPerderFoco(fieldApellidos, ".+");
		validarAlPerderFoco(fieldDni, "\\d{8}[A-Za-z]");
		validarAlPerderFoco(fieldTelefono, "\\d{9}");
	}
	
	/**
	 * Añade una fila con una etiqueta a la izquierda y un campo de texto que se estira a la derecha.
	 *
	 * @param etiqueta etiqueta de la fila
	 * @param texto    campo de texto de la fila
	 * @param fila     número de fila dentro del GridBagLayout
	 */
	private void anadirFila(JLabel etiqueta, JTextField texto, int fila) {
		gridBagConstraints.gridx = 0;
		gridBagConstraints.gridy = fila;
		gridBagConstraints.weightx = 0;
		gridBagConstraints.fill = GridBagConstraints.NONE;
		this.add(etiqueta, gridBagConstraints);
		
		gridBagConstraints.gridx = 1;
		gridBagConstraints.weightx = 1.0;
		gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
		this.add(texto, gridBagConstraints);
	}

	/**
	 * Valida el campo cada vez que pierde el foco (clase anónima FocusAdapter)
	 * y colorea su borde según el resultado.
	 *
	 * @param campo     campo de texto a vigilar
	 * @param expresion expresión regular que debe cumplir el texto
	 */
	private void validarAlPerderFoco(JTextField campo, String expresion) {
		campo.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				if (e.isTemporary()) {
					return;
				}
				boolean valido = campo.getText().trim().matches(expresion);
				marcarCampo(campo, valido);
			}
		});
	}
	
	/**
	 * Comprueba un campo contra una expresión regular y colorea su borde.
	 *
	 * @param campo     campo de texto a comprobar
	 * @param expresion expresión regular que debe cumplir el texto
	 * @return true si el texto cumple la expresión
	 */
	private boolean validar(JTextField campo, String expresion) {
		boolean valido = campo.getText().trim().matches(expresion);
		marcarCampo(campo, valido);
		return valido;
	}

	/**
	 * Pone el borde del campo en verde si es válido o en rojo si no lo es.
	 *
	 * @param campo  campo de texto a colorear
	 * @param valido resultado de la validación
	 */
	private void marcarCampo(JTextField campo, boolean valido) {
		campo.setBorder(BorderFactory.createLineBorder(
				valido ? new Color(0, 128, 0) : Color.RED, 2));
	}
	
	/**
	 * Valida los cuatro campos (todos, sin parar en el primer error).
	 *
	 * @return mensajes de los campos incorrectos, o cadena vacía si todo es válido
	 */
	public String comprobarDatos() {
		StringBuilder errores = new StringBuilder();

		if (!validar(fieldNombre, ".+")) {
			errores.append("Nombre: no puede estar vacío.\n");
		}
		if (!validar(fieldApellidos, ".+")) {
			errores.append("Apellidos: no pueden estar vacíos.\n");
		}
		if (!validar(fieldDni, "\\d{8}[A-Za-z]")) {
			errores.append("DNI: debe tener 8 números y 1 letra (por ejemplo, 12345678A).\n");
		}
		if (!validar(fieldTelefono, "\\d{9}")) {
			errores.append("Teléfono: debe tener exactamente 9 dígitos, sin letras ni símbolos.\n");
		}
		return errores.toString();
	}
	
	/** 
	 * @return nombre del cliente sin espacios sobrantes 
	 */
	public String getNombre() {
		return fieldNombre.getText().trim();
	}
	
	/**
	 * @return apellidos del cliente sin espacios sobrantes
	 */
	public String getApellidos() {
		return fieldApellidos.getText().trim();
	}
	
	/**
	 * @return DNI del cliente sin espacios sobrantes
	 */
	public String getDni() {
		return fieldDni.getText().trim();
	}
	
	/**
	 * @return teléfono del cliente sin espacios sobrantes
	 */
	public String getTelefono() {
		return fieldTelefono.getText().trim();   // CORREGIDO: antes devolvía fieldNombre
	}
	
	/**
	 * Vacía los cuatro campos y les devuelve el borde original.
	 */
	public void limpiar() {
		JTextField[] campos = { fieldNombre, fieldApellidos, fieldDni, fieldTelefono };
		for (JTextField campo : campos) {
			campo.setText("");
			campo.setBorder(bordeOriginal);
		}
	}
	
	/**
	 * Coloca el cursor en el campo Nombre.
	 */
	public void ponerFocoEnNombre() {
		fieldNombre.requestFocusInWindow();
	}
}
