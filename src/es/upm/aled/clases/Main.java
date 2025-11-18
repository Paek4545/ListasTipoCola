package es.upm.aled.clases;

import javax.swing.JOptionPane;

public class Main {
		public static void main(String[] args) {
	int opcion = 0;
	int nodoInformacion = 0;
	
	Cola cola = new Cola();
	do {
		try {
			opcion = Integer.parseInt(JOptionPane.showInputDialog(null, 
					"Menu de opciones: \n"
					+ "1. Insertar un nodo.\n"
					+ "2. Extraer un nodo.\n"
					+ "3. Mostrar el contenido de la cola\n"
					+ "4. Salir\n"));
			switch(opcion) {
			case 1: 
				nodoInformacion = Integer.parseInt(JOptionPane.showInputDialog(null,
						"Por favor, ingresa el valor a guardar en el nodo"));
				cola.insertar(nodoInformacion);
				break;
				// Caso 2: Verificar si la cola está vacío o no para extraer luego
			case 2: 
				if (!cola.colaVacia()) {
					JOptionPane.showMessageDialog(null, "Se extrajo un nodo con valor: " + cola.extraer());
				} else {
					JOptionPane.showMessageDialog(null, "La cola está vacía. ");
				}
				break;
				// Mostramos el contenido de la cola
			case 3: 
				cola.mostrarContenido();
				break;
				// Cambiar el variable de opcion a 4:
			case 4: 
				opcion = 4;
				break;
			default:
				JOptionPane.showMessageDialog(null, "Opción no disponible.");
				break;
			}
		} catch (NumberFormatException e) {
		}
		} while( opcion != 4);
		}
}
