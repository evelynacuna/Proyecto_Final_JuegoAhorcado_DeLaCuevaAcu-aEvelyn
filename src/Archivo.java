import java.io.File;
import java.util.Scanner;

public class Archivo {
	Scanner sc = new Scanner (System.in);

	File archivo = new File("palabras.txt");
	
	public void verificarArchivo() {
		if(archivo.exists()) {
			System.out.println("Archivo verificado CORRECTAMENTE!");
		}else {
			System.out.println("Archivo inexistente");
		}
	}
	
	public void llenarArchivo() {
		
	}
	
	public String cargarPalabras() {
		
		return null;
	}
	
	
	public void borrarArchivo() {
		if(!archivo.exists()) {
			System.out.println("Archivo inexistente");
		}else {
			archivo.delete();
		}
	}
	
	public void ordenarPalabras(String[] palabras) {
		
	}
	
	public void menu() {
		
		String opcion;
		
		do {
			System.out.println("-------------- MENU: JUEGO AHORCADO --------------");
			System.out.println("1. Verificar Archivo");
			System.out.println("2. Llenar Archivo con Palabras");
			System.out.println("3. Borrar Archivo");
			System.out.println("4. Jugar");
			System.out.println("5. Salir del juego");
			opcion = sc.nextLine();
			
			switch(opcion) {
			case "1":
				verificarArchivo();
				break;
			
			case "2":
				llenarArchivo();
				break;
				
			case "3":
				borrarArchivo();
				break;
				
			case "4":
				System.out.println("Comenzando el juego....");
				break;
				
			case "5": 
				System.out.println("Saliendo del juego.....");
				break;
				
			default:
				System.out.println("Opcion no valida. Intente otra vez");
			}
		}while(opcion != "5");
	}
}
