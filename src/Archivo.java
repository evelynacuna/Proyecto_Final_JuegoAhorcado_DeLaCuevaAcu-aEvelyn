import java.io.File;

public class Archivo {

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
		
	}
}
