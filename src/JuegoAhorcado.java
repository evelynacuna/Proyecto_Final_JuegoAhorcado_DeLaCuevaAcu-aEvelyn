import java.util.Random;
import java.util.Scanner;

public class JuegoAhorcado {
	Scanner sc = new Scanner(System.in);
	
	Random random = new Random();
	static char []abc = {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','Ñ','O','P','Q','R','S','T','U','V','W','X','Y','Z'};
	
	
	public String elegirPalabra (String[] palabras, int esp, int eng) {
		
		int posicionPal = random.nextInt(palabras.length);
		
		String palabra = palabras[posicionPal];
		if(posicionPal< esp) {
			System.out.println("Estoy pensando en una palabra en ESPAÑOL");
		}else {
			System.out.println("Estoy pensando en una palabra en INGLÉS");
		}
		
		return palabra;
	}
	
	public void inicioAhorcado(String [] palabras, int esp, int eng) {
		
	}
	
	public boolean seAdivinoPalabra(String palabraRandom, char[] letraIngresada) {
		
		for(int i =0; i<palabraRandom.length();i++) {
			char c = palabraRandom.charAt(i);
			
			boolean encontrado = false;
			
			for(int j = 0; j<letraIngresada.length; j++) {
				if(c == letraIngresada[j]) {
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
	
	public String obtenerPalabraAdivinada(String palabraRandom, char []letraIngresada) {
		String palabraAdivinada = "";
		
		for(int i =0; i<palabraRandom.length(); i++) {
			char letra =palabraRandom.charAt(i);
			boolean find = false;
			
			for (int j = 0; j<letraIngresada.length; j++) {
				if(letra==letraIngresada[j]) {
					find = true;
					break;
				}
			}
			
			if(find) {
				palabraAdivinada += letra + " ";
			}else {
				palabraAdivinada += "_";
			}
		}
		
		
		
		return palabraAdivinada;
	}
	
	
	public String obtenerLetrasDisponibles(char[] letrasIngresadas) {
		String letrasDisponibles = "";
		
		for (int i = 0; i < abc.length ;i++) {
			boolean find = false;
			
			for (int j = 0; j<letrasIngresadas.length; j++) {
				if(abc[i] == letrasIngresadas[i]) {
					find = true;
					break;
				}
			}
			
			if(!find) {
				letrasDisponibles += abc[i] + " ";
			}else {
				letrasDisponibles +=  "_";
			}
		}
		
		return letrasDisponibles;
	}
}
