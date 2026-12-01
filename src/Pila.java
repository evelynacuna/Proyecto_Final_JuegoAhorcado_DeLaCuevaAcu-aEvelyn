
public class Pila {

	private char[] letraIngresada;
	private int peak;
	
	public Pila(int tamaño) {
		letraIngresada = new char [tamaño];
		peak = -1;
	}
	
	public void insertarLetra(char letra) {
		if(pilaVacia()) {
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
		
	}
	
	public char mostrarCima() {
		return '\0';
	}
	
	public int cantidadLetras() {
		return 0;
	}
	
	public boolean letraRepetida(char c) {
		return false;
	}
	
	public char[] obtenerLetras() {
		
	}
	
	public void eliminarLetras() {
		
	}
}
