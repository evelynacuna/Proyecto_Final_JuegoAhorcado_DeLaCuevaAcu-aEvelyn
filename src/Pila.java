
public class Pila {

	private char[] letraIngresada;
	private int peak;
	
	public Pila(int tamaño) {
		letraIngresada = new char [tamaño];
		peak = -1;
	}
	
	public void insertarLetra(char letra) {
		if(!pilaLlena()) {
			peak++;
			letraIngresada[peak] = letra;
			
		}else {
			System.out.println("La pila se encuentra llena");
		}
			
		}
	
	private boolean pilaLlena() {
		
		return peak == letraIngresada.length-1;
	}
	
	
	private boolean pilaVacia() {
		
		return peak == -1;
		
	}
	
	public void eliminarCima() {
		if(pilaVacia()) {
			System.out.println("La cima se encuentra vacia");
		}else {
			letraIngresada[peak] = '\0';
			peak--;
		}
	}
	
	public char mostrarCima() {
		if(!pilaVacia()) {
			return letraIngresada[peak];
		}
		return '\0';
	}
	
	public int cantidadLetras() {
		
		return peak+1;
	}
	
	public boolean letraRepetida(char c) {
		for (int i = 0; i <= peak; i++) {
			if(letraIngresada[i]== c) {
			return true;
			}
		}
		return false;
	}
	
	public char[] obtenerLetras() {
		char[] tamañoLetras = new char[peak+1];
		
		for (int i = 0; i <= peak; i++) {
			tamañoLetras[i] = letraIngresada[i];
		}
		return tamañoLetras;
	}
	
	public void eliminarLetras() {
		if(peak >= 0) {
			peak = -1;
			System.out.println("La pila ha sido ELIMINADA");
		}
	}
}
