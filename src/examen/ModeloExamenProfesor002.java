package examen;

import java.util.Random;
import java.util.Scanner;

public class ModeloExamenProfesor002 {
	
	/* =========================================================================
	 * BLOQUE 1: VARIABLES GLOBALES (ESTADÍSTICAS)
	 * Las usamos para llevar la cuenta a lo largo de toda la ejecución del menú,
	 * independientemente de en qué opción entremos.
	 * ========================================================================= */
	static int marcadosComoAlterados;
//	static String mensajeConMayorLongitud;

	public static void main(String[] args) {
		
		/* PATRÓN BASE DE DATOS EN MEMORIA:
		 * Un array de Strings inicializado directamente simulando registros que vamos a analizar. */
		String[] mensajes = { "LA NIEBLA CUBRE EL PUENTE", "NO MIRES DETRÁS DE LA PUERTA",
				"EL RELOJ SUENA A MEDIANOCHE", "LAS SOMBRAS SABEN TU NOMBRE", "TODO MENSAJE DEJA UNA HUELLA",
				"EL ECO REPITE LA VERDAD", "ALGUIEN ESCONDE ALGO AQUI", "NUNCA APAGUES LA RADIO" };

		Scanner sc = new Scanner(System.in);

		int contadorLetras;
		int posicionArrayFrases;
		String mensajeExtraido;
		int respuestaMenu;
		int numeroMensajesConPalabra = 0;
		String palabraABuscar = "";
		char letraABuscar;

		/* =========================================================================
		 * BLOQUE 2: MENÚ DE OPCIONES
		 * ========================================================================= */
		System.out.println("\nARCHIVO DE LOS ECOS");
		System.out.println("----------------------------------------------");
		System.out.println("1. Mostrar mensajes");
		System.out.println("2. Contar letra en un mensaje");
		System.out.println("3. Extraer mensaje oculto");
		System.out.println("4. Buscar palabra en todos los mensajes");
		System.out.println("5. Marcar mensaje como alterado");
		System.out.println("6. Mostrar palabra más larga de un mensaje");
		System.out.println("7. Mostrar estadísticas generales");
		System.out.println("8. Salir");
		System.out.println("----------------------------------------------");
		
		// PATRÓN BUCLE INFINITO CONTROLADO: Mantiene el menú vivo hasta que finDePrograma sea true
		boolean finDePrograma = false;

		// BUCLE HASTA QUE SE MARCA SALIR
		while (!finDePrograma) {

			System.out.println("Elige una opción del MENÚ para continuar con el programa");
			respuestaMenu = sc.nextInt();

			/* PATRÓN SELECTOR DE FLUJO (SWITCH):
			 * La herramienta perfecta para menús. Cada 'case' es una opción y
			 * el 'break' evita que se ejecuten las opciones de abajo. */
			switch (respuestaMenu) {
			case 1: {
				System.out.println("Mostrando mensajes...");
				mostrarMensajes(mensajes);
				break;
			}
			case 2: {
				System.out.println("Accediendo a contar letras en un mensaje...");
				System.out.println("Introduce la posición del mensaje que quieres buscar");
				// Llamo a la funcion mostrar mensajes para recordar al usuario las posiciones
				mostrarMensajes(mensajes);
				posicionArrayFrases = sc.nextInt();
				
				/* PATRÓN VALIDACIÓN PREVIA DE ÍNDICE:
				 * ANTES de usar mensajes[posicionArrayFrases], comprobamos que el índice
				 * exista. Así evitamos el temido ArrayIndexOutOfBoundsException. */
				if (esIndiceValido(mensajes, posicionArrayFrases)) {
					System.out.println("Introduce la letra que quieres buscar en un mensaje concreto");
					letraABuscar = sc.next().charAt(0);

					// Contador de letras
					contadorLetras = contarLetra(mensajes[posicionArrayFrases], letraABuscar);
					System.out.println("La letra aparece: " + contadorLetras + " veces.");
				} else {
					System.out.println("Índice incorrecto. El mensaje no existe");
				}
				break;
			}
			case 3: {
				System.out.println("Accediendo a extraer mensaje oculto");
				System.out.println("Introduce la posición del mensaje que quieres buscar");
				// Llamo a la funcion mostrar mensajes para recordar al usuario las posiciones
				mostrarMensajes(mensajes);
				posicionArrayFrases = sc.nextInt();
				if (esIndiceValido(mensajes, posicionArrayFrases)) {
					mensajeExtraido = extraerMensajeOculto(mensajes[posicionArrayFrases]);
					System.out.println("Mensaje extraido: " + mensajeExtraido);
				} else {
					System.out.println("Índice incorrecto. El mensaje no existe");
				}
				break;
			}
			case 4: {
				/* PATRÓN LIMPIEZA DE BUFFER (VITAL EN MENÚS):
				 * Venimos de leer un sc.nextInt() en el switch. Si ahora queremos
				 * leer texto con nextLine(), OBLIGATORIO limpiar el buffer antes. */
				sc.nextLine();
				System.out.println("Accediendo a buscar palabra en todos los mensajes...");
				System.out.println("Introduce la palabra que quieres buscar en los mensajes (frases)");
				palabraABuscar = sc.nextLine();

				numeroMensajesConPalabra = buscarMensajesConPalabra(mensajes, palabraABuscar.toUpperCase());
				System.out.println("Numero de mensajes que contiene la palabra introducida: " + numeroMensajesConPalabra);
				break;
			}
			case 5: {
				System.out.println("Accediendo a: Marcar mensaje como alterado");
				System.out.println("Introduce la posición del mensaje que quieres buscar");
				// Llamo a la funcion mostrar mensajes para recordar al usuario las posiciones
				mostrarMensajes(mensajes);
				posicionArrayFrases = sc.nextInt();
				if (esIndiceValido(mensajes, posicionArrayFrases)) {
					if (marcarAlterado(mensajes, posicionArrayFrases)) {
						System.out.println("EL MENSAJE ESTÁ ALTERADO");
					} else {
						System.out.println("El mensaje NO está alterado");
					}
				} else {
					System.out.println("Índice incorrecto. El mensaje no existe");
				}
				break;
			}
			case 6: {
				System.out.println("Accediendo a: Mostrar la palabra más larga");
				System.out.println("Introduce la posición del mensaje que quieres buscar");
				// Llamo a la funcion mostrar mensajes para recordar al usuario las posiciones
				mostrarMensajes(mensajes);
				posicionArrayFrases = sc.nextInt();

				String palabraMasLarga;
				if (esIndiceValido(mensajes, posicionArrayFrases)) {
					palabraMasLarga = palabraMasLarga(mensajes[posicionArrayFrases]);
					System.out.println("La palabra más larga es: " + palabraMasLarga);
				} else {
					System.out.println("Índice incorrecto. El mensaje no existe");
				}
				break;
			}
			case 7: {
				System.out.println("Mostrando estadisticas generales...");
				mostrarEstadisticas(mensajes);
				break;
			}
			case 8: {
				System.out.println("Saliendo del programa...");
				System.out.println("¡¡Hasta luego!!");
				// Cambia la bandera a true y rompe el while en la siguiente evaluación
				finDePrograma = true;
				break;
			}
			default: {
				/* PATRÓN DEFAULT EN SWITCH:
				 * Captura cualquier número que no esté entre 1 y 8. */
				System.out.println("ERROR. Por favor, elige una de las opciones mostradas en pantalla");
				System.out.println("----------------------------------------------");
				// ... (reimpresión del menú)
			}
			} // Fin del switch
		} // Fin del while

		sc.close();
	}

	/* =========================================================================
	 * BLOQUE 3: MÉTODOS DE PROCESAMIENTO
	 * ========================================================================= */

	/**
	 * Muestra mensajes indicando su índice
	 */
	public static void mostrarMensajes(String[] mensajes) {
		for (int i = 0; i < mensajes.length; i++) {
			System.out.println(i + ". " + mensajes[i]);
		}
	}

	/**
	 * Método para validar índice. True si existe en el array. False si no existe.
	 */
	public static boolean esIndiceValido(String[] mensajes, int indice) {
		boolean esIndiceValido = false;
		
		// PATRÓN LÍMITES DE ARRAY 1D: Mayor o igual a 0, y menor o igual que length - 1 (o menor estricto que length)
		if (indice >= 0 && indice <= mensajes.length - 1) {
			esIndiceValido = true;
		}

		return esIndiceValido;
	}

	/**
	 * Cuenta cuántas veces aparece una letra en un mensaje
	 */
	public static int contarLetra(String mensaje, char letra) {
		int contadorLetras = 0;
		char[] almacenLetras;
		
		/* PATRÓN NORMALIZACIÓN DE BÚSQUEDA:
		 * Pasamos toda la frase a minúsculas y la letra también. Así no importa
		 * si el usuario mete 'A' o 'a', las encontrará todas. */
		almacenLetras = mensaje.toLowerCase().toCharArray();
		char letraMinuscula;
		letraMinuscula = Character.toLowerCase(letra);

		for (int i = 0; i < almacenLetras.length; i++) {
			if (letraMinuscula == almacenLetras[i]) {
				contadorLetras++;
			}
		}

		return contadorLetras;
	}

	/**
	 * Elimina espacios de una cadena
	 */
	public static String quitarEspacios(String mensaje) {
		String mensajeSinEspacios;
		
		// PATRÓN ELIMINACIÓN RÁPIDA: replace("lo que quito", "por lo que lo sustituyo")
		mensajeSinEspacios = mensaje.replace(" ", "");

		return mensajeSinEspacios;
	}

	/**
	 * Extrae caracteres saltando posiciones (ej: los pares)
	 */
	public static String extraerMensajeOculto(String mensaje) {
		String mensajeExtraido = "";
		String mensajeSinEspacios;
		mensajeSinEspacios = quitarEspacios(mensaje);

		/* PATRÓN SALTO EN BUCLE:
		 * El incremento no siempre tiene que ser i++. Al hacer i = i + 2, 
		 * extraes letras alternas (índice 0, 2, 4...). */
		for (int i = 0; i < mensajeSinEspacios.length(); i = i + 2) {
			mensajeExtraido += mensajeSinEspacios.substring(i, i + 1);
		}
		return mensajeExtraido;
	}

	/**
	 * Devuelve cuántos mensajes contienen esa palabra
	 */
	public static int buscarMensajesConPalabra(String[] mensajes, String palabra) {
		int contadorPalabras = 0;

		for (int i = 0; i < mensajes.length; i++) {
			/* PATRÓN CONTAINS (BÚSQUEDA SUBSTRING):
			 * .contains() es magia. Busca si un trozo de texto está dentro de otro.
			 * De nuevo, pasamos ambos a minúsculas para evitar problemas de formato. */
			if (mensajes[i].toLowerCase().contains(palabra.toLowerCase())) {
				contadorPalabras++;
			}
		}
		return contadorPalabras;
	}

	/**
	 * Modifica un elemento del array
	 */
	public static boolean marcarAlterado(String[] mensajes, int indice) {
		boolean seHaMarcado = false;
		if (esIndiceValido(mensajes, indice)) {

			/* PATRÓN MODIFICACIÓN DE ARRAY:
			 * Reescribimos el valor que hay en el índice i concatenándole un prefijo. */
			mensajes[indice] = "[ALTERADO]" + mensajes[indice];
			seHaMarcado = true;
			
			// Actualizamos la estadística global
			marcadosComoAlterados++;

			System.out.println(mensajes[indice]);
		}

		return seHaMarcado;
	}

	/**
	 * Busca la palabra más larga en un String
	 */
	public static String palabraMasLarga(String mensaje) {
		String[] almacenPalabras;
		String palabraMasLarga = "";
		
		/* PATRÓN TROCEADO DE FRASES (SPLIT):
		 * .split(" ") coge una frase entera y devuelve un array donde cada
		 * posición es una palabra, usando el espacio como tijera de corte. */
		almacenPalabras = mensaje.split(" ");
		
		/* PATRÓN BÚSQUEDA DEL MAYOR:
		 * Asumimos que el "mayor" es vacío. Si la palabra actual es más larga
		 * que nuestro "mayor" actual, sobrescribimos el valor. */
		for (int i = 0; i < almacenPalabras.length; i++) {
			if (almacenPalabras[i].length() > palabraMasLarga.length()) {
				palabraMasLarga = almacenPalabras[i];
			}
		}
		
//		// Actualizamos estadística global
//		mensajeConMayorLongitud = palabraMasLarga;

		return palabraMasLarga;
	}

	/**
	 * Imprime contadores y procesa datos masivos
	 */
	public static void mostrarEstadisticas(String[] mensajes) {
	    int contadorLetrasA = 0;
	    
	    // 1. Número de mensajes
	    System.out.println("Número de mensajes: " + mensajes.length);
	    
	    // 2. Alterados (Esto sí está bien como global porque cuenta las acciones del usuario)
	    System.out.println("Marcados como alterados: " + marcadosComoAlterados);

	    // 3. Calculamos el mensaje más largo RECORRIENDO el array ahora mismo
	    String mensajeMasLargo = ""; // Empezamos con uno vacío
	    for (int i = 0; i < mensajes.length; i++) {
	        // Si el mensaje actual es más largo que el que teníamos guardado, lo sustituimos
	        if (mensajes[i].length() > mensajeMasLargo.length()) {
	            mensajeMasLargo = mensajes[i];
	        }
	    }
	    System.out.println("Mensaje con mayor longitud: " + mensajeMasLargo);

	    // 4. Contar la letra A (¡Tu lógica excelente!)
	    for (int i = 0; i < mensajes.length; i++) {
	        contadorLetrasA += contarLetra(mensajes[i], 'a');
	    }
	    System.out.println("Número de veces que aparece la letra A en todos los mensajes: " + contadorLetrasA);
	}
}