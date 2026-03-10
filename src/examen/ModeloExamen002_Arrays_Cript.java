package examen;

import java.util.Random;
import java.util.Scanner;

public class ModeloExamen002_Arrays_Cript {
	
	/* =========================================================================
	 * BLOQUE 1: VARIABLES GLOBALES (ESTADO DEL JUEGO)
	 * ========================================================================= */
	// Declaro e inicializo abecedario ordenado
	static char[][] abecedario = { { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i' },
			{ 'j', 'k', 'l', 'm', 'n', 'ñ', 'o', 'p', 'q' }, { 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z' } };
	// Declaro e inicializo las frases
	static String[] frases = {
			"las guerras seguiran mientras el color de la piel siga siendo mas importante que el de los ojos",
			"aprende a vivir y sabras morir bien", "cada dia sabemos mas y entendemos menos",
			"el dinero no puede comprar la vida", "la verdadera sabiduria esta en reconocer la propia ignorancia" };
	// Frase con la que se va a jugar
	static String fraseReal = "";
	// Frase codificada
	static String fraseCodificada = "";
	static Random rd = new Random();

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		/* PATRÓN BANDERAS DE CONTROL:
		 * Controlan la salida de los bucles. 'sonDistintas' controla el juego completo,
		 * 'entradaValida' controla que el usuario no rompa el Scanner. */
		// Booleano de fin de partida
		boolean sonDistintas = true;
		// Variable para almacenar el resultado del Scanner donde el usuario introducirá el código
		int codigoUsuario;
		// Para almacenar la letra del usuario a la que se refiere con el código anterior
		char letraUsuario;
		// Variable de control para cuando ocurre una exception
		boolean entradaValida = false;

		System.out.println("Bienvenidos al juego del CRIPTOGRAMA");
		
		/* =========================================================================
		 * BLOQUE 2: PREPARACIÓN DE LA PARTIDA (INICIALIZACIÓN)
		 * ========================================================================= */
		// Desordena el abecedario
		System.out.println("Desordenando abecedario...");
		desordenaAbecedario();
		// Selecciona de forma aleatoria la frase con la que se va a jugar
		System.out.println("Seleccionando frase con la que jugar...");
		eligeFrase();
		// Se codifica la frase
		System.out.println("Codificando la frase seleccionada...");
		codificaFrase();

		/* =========================================================================
		 * BLOQUE 3: BUCLE PRINCIPAL DEL JUEGO
		 * ========================================================================= */
		// Siempre que sea distinto la fraseReal y fraseCodificada se repetirá este bucle/bandera
		while (sonDistintas) {
			// Muestro abecedario para verificar que funciona correctamente el programa
			mostrarAbecedario();
			System.out.println();
			
			// Imprime en pantalla el estado actual de la frase codificada
			System.out.println("Frase codificada:");
			System.out.println(fraseCodificada);
			
			// PATRÓN RESETEO DE BANDERA INTERIOR: Vital para que vuelva a pedir datos en el sig. turno
			entradaValida = false;
			
			/* =========================================================================
			 * BLOQUE 4: VALIDACIÓN BLINDADA (Try-Catch)
			 * ========================================================================= */
			// Uso la variable de control para cuando el usuario introduce un codigo inválido, volver aqui
			while (!entradaValida) {
				try {
					System.out.println("Introduce un código");
					codigoUsuario = sc.nextInt();
					System.out.println("Introduce una letra");
					
					// PATRÓN LECTURA DE CHAR: La fórmula mágica para leer un solo carácter
					letraUsuario = sc.next().charAt(0);
					
					// Cambio la entradaValida a true para salir del bucle while ed control
					entradaValida = true;
					
					// Lógica de comprobación indicando al usuario si acertó o no e indicandoselo mediante un print
					if (compruebaCodigo(codigoUsuario, letraUsuario)) {
						System.out.println("Has acertado");
					} else {
						System.out.println("No has acertado");
					}
					
					// Uso del método para comprobar si hay victoria
					if (sonIguales()) {
						System.out.println("Has adivinado la frase oculta");
						// Cambio la variable bandera a false para que salga del bucle general while(sonDistintas)
						sonDistintas = false;
					}
				} catch (Exception e) {
					/* PATRÓN PROTECCIÓN DE SCANNER: 
					 * Si introduce letras en el código numérico, el programa no explota. */
					System.out.println("Error de formato, código inválido");
					// Tras capturar la excepción, reseteo el buffer con el código inválido
					sc.nextLine();
				}
			}
		} // Fin del bucle principal
		
		// Mensaje final felicitando y fin del programa
		System.out.println("¡Enhorabuena!¡Has ganado!");
		System.out.println("----------------------------");
		System.out.println("Fin del programa...");
		sc.close();
	}

	/* =========================================================================
	 * MÉTODOS AUXILIARES
	 * ========================================================================= */

	/**
	 * Desordena el abecedario, pero intercambiando las letras, para que no se repitan
	 */
	public static void desordenaAbecedario() {
		int filaAleatoria;
		int columnaAleatoria;
		
		/* PATRÓN INTERCAMBIO (SWAP):
		 * Siempre hace falta una variable "puente" (auxiliar) para no machacar 
		 * el dato al sobrescribir una posición con otra. */
		char variableAuxiliar;

		// Bucle para recorrer las filas
		for (int i = 0; i < abecedario.length; i++) {
			// Bucle para recorrer las columnas
			for (int j = 0; j < abecedario[i].length; j++) {
				filaAleatoria = rd.nextInt(abecedario.length);
				columnaAleatoria = rd.nextInt(abecedario[0].length);
				
				// Variable auxiliar para almacenar cada posicion y luego en la misma iteración poder intercambiar las posiciones
				variableAuxiliar = abecedario[i][j];
				abecedario[i][j] = abecedario[filaAleatoria][columnaAleatoria];
				// Aquí se produciría el intercambio
				abecedario[filaAleatoria][columnaAleatoria] = variableAuxiliar;
			}
		}
	}

	/**
	 * Elige aleatoriamente una frase del Array frases y la almacena en el String fraseReal
	 */
	public static void eligeFrase() {
		int posicionFraseAleatoria;
		posicionFraseAleatoria = rd.nextInt(frases.length);
		fraseReal = frases[posicionFraseAleatoria];
	}

	/**
	 * Función EXTRA para recibir una letra y que te devuelva su código
	 * @param letra a buscar
	 * @return cadena con el código en formato String, para que después se pueda buscar como String
	 */
	public static String buscarCoordenadas(char letra) {
		String cadenaCodigo = "";
		
		/* PATRÓN DE BÚSQUEDA EN MATRIZ:
		 * Recorremos todo, y cuando el contenido (abecedario[i][j]) coincide con lo que 
		 * buscamos (letra), guardamos sus índices (i, j) como coordenadas. */
		for (int i = 0; i < abecedario.length; i++) {
			for (int j = 0; j < abecedario[i].length; j++) {
				if (abecedario[i][j] == letra) {
					cadenaCodigo = cadenaCodigo + i + j;
				}
			}
		}
		return cadenaCodigo;
	}

	/**
	 * Método para codificar la frase
	 */
	public static void codificaFrase() {
		// Variable para almacenar la letra actual de cada posición del String fraseReal
		char letraActual;
		
		/* PATRÓN RECORRIDO DE STRING LETRA A LETRA:
		 * Usamos frase.length() en el for y frase.charAt(i) dentro. */
		// Debemos recorrer la longitud DE LA FRASE (no del abecedario)
		for (int i = 0; i < fraseReal.length(); i++) {
			// Almaceno el valor de cada posición del String fraseReal, para usarla después
			letraActual = fraseReal.charAt(i);

			// Si es espacio, ponemos doble espacio como pide el enunciado
			if (letraActual == ' ') {
				fraseCodificada += "  ";
			} else {
				// Buscamos las coordenadas con el método EXTRA y le concatenamos el espacio separador
				fraseCodificada += buscarCoordenadas(letraActual) + " ";
			}
		}
	}

	/**
	 * @param codigo. el código de la frase codificada
	 * @param letra.  la letra a la que se refiere el usuario tras introducir codigo
	 * @return TRUE si has acertado el código respecto a la letra introducida. FALSE si no
	 */
	public static boolean compruebaCodigo(int codigo, char letra) {
		boolean hasAcertado = false;
		int fila;
		int columna;
		
		/* PATRÓN DESCOMPOSICIÓN MATEMÁTICA:
		 * Para un número de 2 cifras (ej. 15):
		 * / 10 saca las decenas (1)
		 * % 10 saca las unidades (5) */
		// Para sacar el primer valor del código introducido (ej: codigo=15. Pues sería el 1)
		fila = codigo / 10;
		// Para sacar el segundo valor del código introducido (el resto de la división)
		columna = codigo % 10;
		
		// Condición de comprobación donde se comprueba a partir de la posicion del abecedario con fila y columna
		if (abecedario[fila][columna] == letra) {
			hasAcertado = true;
			// Para convertir un int a cadena, y poder luego utilizarlo
			String codigoExacto = fila + "" + columna;
			
			/* PATRÓN SUSTITUCIÓN MASIVA:
			 * .replace() cambia TODAS las apariciones de ese código por la letra en toda la frase de golpe. */
			// Le asigno y reemplazo a fraseCodificada el String de codigoExacto, por el valor de la letra introducida (asi se destaparia el código)
			fraseCodificada = fraseCodificada.replace(codigoExacto, String.valueOf(letra));
		}
		return hasAcertado;
	}

	/**
	 * Método de comprobación de victoria, para comprobar si la frase codificada y la frase real son iguales
	 * @return
	 */
	public static boolean sonIguales() {
		boolean sonIguales = false;
		
		/* PATRÓN NORMALIZACIÓN ANTES DE COMPARAR:
		 * Como la frase codificada tiene un montón de espacios por cómo la hemos construido,
		 * la forma más infalible de ver si son iguales es quitarle los espacios a ambas
		 * usando .replace(" ", "") y comparar el texto puro. */
		if (fraseCodificada.replace(" ", "").equals(fraseReal.replace(" ", ""))) {
			sonIguales = true;
		}
		return sonIguales;
	}

	/**
	 * Método extra para poder verificar si el programa funciona correctamente de
	 * forma rápida, imprimiento el abecedario
	 */
	public static void mostrarAbecedario() {
		System.out.println("\t0\t1\t2\t3\t4\t5\t6\t7\t8\t");
		for (int i = 0; i < abecedario.length; i++) {
			System.out.print(i + "\t");
			for (int j = 0; j < abecedario[i].length; j++) {
				System.out.print(abecedario[i][j] + "\t");
			}
			System.out.println();
		}
	}
}