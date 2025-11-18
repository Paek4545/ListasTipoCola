package es.upm.aled.clases;

import javax.swing.JOptionPane;

public class Cola {
	private Nodo inicioCola;
	private Nodo finalCola;
	String cola = "";
	
	public Cola() {
		inicioCola = null;
		finalCola = null;
		
	}
	
	// Método para saber si la cola está vacía
	public boolean colaVacia() {
		if (inicioCola == null) {
			return true;
		} else {
			return false;
		}
	}
	
	//Método para insertar a la cola
	public void insertar(int informacion) {
		Nodo nuevoNodo = new Nodo();
		nuevoNodo.informacion = informacion;
		nuevoNodo.siguiente = null;
		
		if (colaVacia()) {
			inicioCola = nuevoNodo;
			finalCola = nuevoNodo;
		} else {
			finalCola.siguiente = nuevoNodo;
			finalCola = nuevoNodo;
		}
	}
	// Método para extraer de la cola
	public int extraer() {
		if (!colaVacia()) {
			int informacion = inicioCola.informacion;
			if (inicioCola == finalCola) { // Último elemento en la cola
				inicioCola = null;
				finalCola = null;
			} else {
				inicioCola = inicioCola.siguiente;
			}
			return informacion;
		} else {
			return Integer.MAX_VALUE;
		}
	}
	
	// Método para mostrar el contenido de la cola
	public void mostrarContenido() {
		Nodo recorrido = inicioCola;
		String colaInvertida = "";
		
		while(recorrido != null) {
			cola += recorrido.informacion + " ";
			recorrido = recorrido.siguiente; // Enlaces hacia los siguiente nodos o elementos de la cola
		}
		String cadena[]  = cola.split(" "); // Invertimos la cadena
		// 10 20 30
		// 30 20 10
		
		for (int i = cadena.length -1; i >= 0; i--) {
			colaInvertida += " " + cadena[i];
			
		}
		
		JOptionPane.showMessageDialog(null, colaInvertida);
		cola = "";
		
	}
}
