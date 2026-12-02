import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Archivo {

	Pila pila;
	JuegoAhorcado ja;
	Scanner sc = new Scanner(System.in);
	boolean verificado = false;

	File archivo = new File("palabras.txt");

	public void verificarArchivo() {

		if (!archivo.exists()) {
			System.out.println("\nArchivo inexistente");
		} else if (archivo.exists()) {
			System.out.println("\nArchivo verificado CORRECTAMENTE");
			verificado = true;
		} else {
			System.out.println("\nEl archivo ya ha sido verificado");
		}

	}

	private int esp = 0; // Para las palabras en español
	private int eng = 0; // Para las palabras en ingles
	private int n; // Cantidad de palabras a ingresar

	public int getEsp() {
		return esp;
	}

	public void setEsp(int esp) {
		this.esp = esp;
	}

	public int getEng() {
		return eng;
	}

	public void setEng(int eng) {
		this.eng = eng;
	}

	public int getN() {
		return n;
	}

	public void setN(int n) {
		this.n = n;
	}

	public void llenarArchivo() {

		
		FileWriter fw = null;
		PrintWriter pw = null;

		try {

			System.out.println("\n===== LLENAR ARCHIVO =====");

			while (true) { // Este while(true) nos ayuda ha que el bucle se repita infinitamente hasta que
							// entre a la condición

				System.out.print("\nIngrese la cantidad de palabras con las que desea jugar: ");

				try {
					n = sc.nextInt();
					sc.nextLine();
					if (n <= 0) {
						System.out.println("\nError. Debe de ingresar un número mayor a 0");
						continue;
					}

					break;
				} catch (InputMismatchException e) {
					System.out.println("\nError. Debe de ingresar un NÚMERO");
					sc.nextLine();
				}

			}

			String palabras[] = new String[n];

			do {
				while (true) {
					System.out.print("\n¿Cuántas en español?: ");

					try {
						int cantEsp = sc.nextInt();
						// esp = cantEsp;
						// pw.println(esp);
						sc.nextLine();
						if (cantEsp < 0 || cantEsp > n) {
							System.out.println("\nERROR!. Cantidad incorrecta");
							continue;
						}
						esp = cantEsp;
						break;
					} catch (InputMismatchException e) {
						System.out.println("ERROR!. Debe de ingresar un NÚMERO");
						sc.nextLine();
					}
				}
				while (true) {
					System.out.print("¿Cuantás en inglés?: ");

					try {
						int cantEng = sc.nextInt();
						// eng = cantEng;
						// pw.println(eng);
						sc.nextLine();

						if (eng < 0 || cantEng > n) {
							System.out.println("\n ERROR! Cantidad incorrecta");
							continue;
						}
						eng = cantEng;
						break;
					} catch (InputMismatchException e) {
						System.out.println("ERROR!. Debe de ingresar un NÚMERO");
						sc.nextLine();
					}

				}

				if ((esp + eng) > n) {
					System.out.println(
							"\nEstas intentando de ingresar MÁS palabras de las que indicaste!!. Intenta otra vez");
				} else if ((esp + eng) < n) {
					System.out.println("\nEstas ingresando MENOS palabras de las que indicaste!!. Intenta otra vez");
				} else if ((esp + eng) == n) {

					fw = new FileWriter(archivo);
					pw = new PrintWriter(fw);

					pw.println(esp);
					pw.println(eng);

					if (esp > 0) {
						String wo2 = "";
						System.out.println("\n----- Palabras en ESPAÑOL ----");

						boolean guardado = false;
						while (!guardado) {
							while (wo2.equals("")) {
								int i = 0;
								for (i = 0; i < esp; i++) {
									System.out.print("Palabra " + (i + 1) + ": ");
									String wo = sc.nextLine().toUpperCase().trim();

									wo2 = wo;
									if (wo2.matches("[A-ZÁÉÍÓÜÚÑ]+")) {

										pw.println(wo2);
										continue;
									} else {
										i = i - 1;
										System.out.println("ERROR! Solo debes ingresar letras. Intenta otra vez");

									}
								}

								guardado = true;
							}

						}
					}

					if (eng > 0) {
						String wo1g = "";
						System.out.println("\n----- Palabras en Inglés -----");
						int i = 0;
						int contador = 0;
						boolean guardado = false;
						while (!guardado) {
							while (wo1g.equals("")) {
								for (i = esp; i < palabras.length; i++) {
									contador++;
									System.out.print("Palabra " + contador + ": ");
									String wo2 = sc.nextLine().toUpperCase().trim();
									wo1g = wo2;
									if (wo1g.matches("[A-Z]+")) {
										pw.println(wo1g);
									} else {
										contador--;
										i = i - 1;
										System.out.println("ERROR! Solo debes de ingresar letras. Intenta otra vez");
									}

								}
								guardado = true;
							}
						}
					}
				}
			} while ((esp + eng) != n);

			System.out.println("\nPalabras guardadas ¡CORRECTAMENTE!");

		
			if (pw != null) {
				pw.close();
			}
		} catch (FileNotFoundException e) {
			System.out.println("No fue posible encontrar el archivo");

		} catch (IOException e) {
			System.out.println("Error de lectura del archivo");
		} catch (NumberFormatException e) {
			System.out.println("Error. debes de ingresar un numero");
		}

	}

	public String[] cargarPalabras() {

		FileReader fr = null;
		BufferedReader br = null;

		String[] palabras = null;

		esp = 0;
		eng = 0;
		n = 0;

		try {
			fr = new FileReader(archivo);
			br = new BufferedReader(fr);

			String lineaEsp = br.readLine();
			String lineaEng = br.readLine();

			if (lineaEsp == null || lineaEng == null) {
				System.out.println("\nERROR! El archivo no esta completo");
				return null;
			}

			int cantEsp = Integer.parseInt(lineaEsp);
			int cantEng = Integer.parseInt(lineaEng);

			if (cantEsp < 0 || cantEng < 0) {
				System.out.println("\nERROR! cantidades del archivo incorrectas");
				return null;
			}

			int totalPalabras = cantEsp + cantEng;

			palabras = new String[totalPalabras];

			for (int i = 0; i < totalPalabras; i++) {
				String linea = br.readLine();

				if (linea == null) {
					System.out.println("\nERROR! Faltan palabras en el archivo");
					return null;
				}

				palabras[i] = linea;

				esp = cantEsp;
				eng = cantEng;
				n = totalPalabras;
			}
			System.out.println("\n==============================");
			System.out.println("Cargando palabras.......");
			System.out.println("Total de palabras cargadas: " + n);

		} catch (FileNotFoundException e) {
			System.out.println("Archivo inexistente");
		} catch (NumberFormatException e) {
			System.out.println("\nERROR! " + e.getMessage());
		} catch (IOException e) {
			System.out.println("\nERROR! No se ha leido el archivo correctamente");
		} finally {

			try {
				if (br != null) {
					br.close();
				}
			} catch (IOException e) {
				System.out.println("\nERROR! no se ha podido cerrar el archivo");
			}
		}
		return palabras;

	}

	public void borrarArchivo() {
		if (!archivo.exists()) {
			System.out.println("\nArchivo inexistente");
		} else {
			try {
				FileWriter fw = new FileWriter(archivo);
				PrintWriter pw = new PrintWriter(fw);

				pw.print("");
				System.out.println("\nEl archivo ha sido borrado CORRECTAMENTE");

				pw.close();
			} catch (IOException e) {
				System.out.println("\nERROR! No se ha podido eliminar el archivo");
			}
		}
	}

	public void ordenarPalabras(String[] palabras) {

		ordenamientoShell(palabras, 0, esp);
		ordenamientoShell(palabras, esp, esp + eng);
	}

	public void ordenamientoShell(String[] palabras, int inicio, int fin) {

		int salto = (fin - inicio) / 2;

		while (salto > 0) {
			for (int i = inicio + salto; i < fin; i++) {
				String aux = palabras[i];

				int j = i;

				while (j - salto >= inicio && palabras[j - salto].compareTo(aux) > 0) {
					palabras[j] = palabras[j - salto];
					j = j - salto;
				}

				palabras[j] = aux;
			}
			salto = salto / 2;
		}

	}

	public void menu() {

		String opcion;

		do {
			System.out.println("\n========== MENU: JUEGO AHORCADO ==========");
			System.out.println("1. Verificar Archivo");
			System.out.println("2. Llenar Archivo con Palabras");
			System.out.println("3. Borrar Archivo");
			System.out.println("4. Jugar");
			System.out.println("5. Salir del juego");
			System.out.print("Elije una opcion: ");
			opcion = sc.nextLine().trim();

			switch (opcion) {
			case "1":

				verificarArchivo();
				break;

			case "2":
				try {
					String linea;

					BufferedReader br = new BufferedReader(new FileReader(archivo));
					if ((linea = br.readLine()) != null) {
						System.out.println("\nERROR! El archivo ya esta lleno");
					} else {
						llenarArchivo();
					}
				} catch (Exception e) {
					System.out.println("ERROR! " + e.getMessage());
				}
				break;

			case "3":
				borrarArchivo();
				
				break;

			case "4":
				// System.out.println(Arrays.toString(cargarPalabras()));
				
				
				System.out.println("\n==============================================================================");
				System.out.println("========================= REGLAS DEL JUEGO ===================================");
				System.out.println("1. Solo tendras 10 intentos para adivinar la palabra");
				System.out.println("2. Solo puedes ingresar una letra a la vez");
				System.out.println("3. Perderas una oportunidad por cada letra equivocada");
				System.out.println("4. El juego terminara cuando adivines la palabra secreta");
				System.out.println("5. Si se agotan tus intentos perderas el juego y se mostrara la palabra secreta");
				System.out.println("===============================================================================");
				String[] palabras = cargarPalabras();
				if (palabras != null) {
					ordenarPalabras(palabras);

					pila = new Pila(27);
					ja = new JuegoAhorcado(pila);
					

					ja.inicioAhorcado(palabras, esp, eng);
				}

				break;

			case "5":
				System.out.println("Saliendo del juego.....");
				break;

			default:
				System.out.println("Opcion no valida. Intente otra vez");
			}
		} while (!opcion.equals("5"));
	}
}
