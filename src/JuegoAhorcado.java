import java.util.Random;
import java.util.Scanner;

public class JuegoAhorcado {
	Scanner sc = new Scanner(System.in);
	Pila pila;
	Oportunidades op;
	

	public JuegoAhorcado(Pila pila) {
		this.pila = pila;
		op = new Oportunidades();
	}

	Random random = new Random();
	static char[] abc = { 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'Ñ', 'O', 'P', 'Q', 'R',
			'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z' };

	public String elegirPalabra(String[] palabras, int esp, int eng) {

		int posicionPal = random.nextInt(palabras.length);

		String palabra = palabras[posicionPal];
		if (posicionPal < esp) {
			System.out.println("Estoy pensando en una palabra en ESPAÑOL");
		} else {
			System.out.println("Estoy pensando en una palabra en INGLÉS");
		}

		return palabra;
	}
	
public void inicioAhorcado(String [] palabras, int esp, int eng) {
		
		String palabraAdivinar = elegirPalabra(palabras, esp, eng);
		
		System.out.println("==========================================");
		System.out.println("¡¡¡COMENCEMOS EL JUEGO!!!");

		boolean adivinada = false;

		while(op.getIntentos()>0 && !adivinada){
			System.out.println("Te quedan " + op.getIntentos() + " intentos");
			System.out.println("PALABRA: " + obtenerPalabraAdivinada(palabraAdivinar, pila.obtenerLetras()));
			System.out.println("LETRAS DISPONIBLES"  + obtenerLetrasDisponibles(pila.obtenerLetras()));
			System.out.println("INGRESA UNA LETRA: ");
			String letter = sc.next().toUpperCase();
			
			
			if(letter.length()!=1) {
				System.out.println("ERROR! Ingresa solo UNA letra. Intenta otra vez");
				continue;
			}
			
			char letra = letter.charAt(0);
			
			boolean correcta = false;
			for(int i = 0; i<abc.length;i++) {
				if(letra == abc[i]) {
					correcta = true;
					break;
				}
			}
			
			if(!correcta) {
				System.out.println("ERROR! Debes de ingresar una LETRA. Intenta otra vez");
				continue;
			}
			
			if(pila.letraRepetida(letra)) {
				System.out.println("ERROR! Ya ingresaste esa letra. Intenta otra vez");
				continue;
			}
			
			pila.insertarLetra(letra);
			
			boolean encontrada = false;
			for(int i =0;i<palabraAdivinar.length(); i++) {
				if(letra == palabraAdivinar.charAt(i)) {
					encontrada = true;
					break;
				}
			}
			
			if(!encontrada) {
				op.descontarIntentos();
				System.out.println("UUUYYY! Esa letra no esta en el palabra ");
				
			}else {
				System.out.println("EXCELENTE! Le atinaste, la letra " + letra + " si se encuentra en la palabra");
			}
			
			adivinada = seAdivinoPalabra(palabraAdivinar, pila.obtenerLetras());
		}
			if(adivinada) {
				System.out.println("FELICIDADES! la palabra era " + palabraAdivinar);
				
			}else {
				System.out.println("Oopss! Se han terminado tus intentos");
				System.out.println("La palabra secreta era " + palabraAdivinar);
			}
			
			pila.eliminarLetras();
			op.reiniciarIntentos();
			
	}

	

	public boolean seAdivinoPalabra(String palabraRandom, char[] letraIngresada) {

		for (int i = 0; i < palabraRandom.length(); i++) {
			char c = palabraRandom.charAt(i);

			boolean encontrado = false;

			for (int j = 0; j < letraIngresada.length; j++) {
				if (c == letraIngresada[j]) {
					encontrado = true;
					break;
				}
			}

			if (!encontrado) {
				return false;
			}
		}
		return true;

	}

	public String obtenerPalabraAdivinada(String palabraRandom, char[] letraIngresada) {
		String palabraAdivinada = "";

		for (int i = 0; i < palabraRandom.length(); i++) {
			char letra = palabraRandom.charAt(i);
			boolean find = false;

			for (int j = 0; j < letraIngresada.length; j++) {
				if (letra == letraIngresada[j]) {
					find = true;
					break;
				}
			}

			if (find) {
				palabraAdivinada += letra + " ";
			} else {
				palabraAdivinada += "_ ";
			}
		}

		return palabraAdivinada;
	}

	public String obtenerLetrasDisponibles(char[] letrasIngresadas) {
		String letrasDisponibles = "";

		for (int i = 0; i < abc.length; i++) {
			boolean find = false;

			for (int j = 0; j < letrasIngresadas.length; j++) {
				if (abc[i] == letrasIngresadas[j]) {
					find = true;
					break;
				}
			}

			if (!find) {
				letrasDisponibles += abc[i] + " ";
			} else {
				letrasDisponibles += "_ ";
			}
		}

		return letrasDisponibles;
	}
}
