package examen;

import java.util.Scanner;

public class Examen_Jaime_Martin {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int respuestaMenu = 0;
		int filaUsuario;
		int columnaUsuario;
		// Para tambien utilizar el try catch
		boolean respuestaValida = false;
	
		// Creación e incialización de sala a todos los asientos en libre (L)
		char[][] sala = new char[6][10];
		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				sala[i][j] = 'L';
			}
		}

		// While de iteracion para que siempre que no sea 7 la opción elegida, se repita
		// de nuevo
		while (respuestaMenu != 7) {
			System.out.println("\nBIENVENIDOS AL PROGRAMA DEL TEATRO");
			System.out.println("-----------------------------------");
			System.out.println("1. Mostrar sala");
			System.out.println("2. Reservar asiento suelto");
			System.out.println("3. Reservar grupo en una fila");
			System.out.println("4. Confirmar reservas (R -> O)");
			System.out.println("5. Cancelar reservas (R -> L)");
			System.out.println("6. Estadisticas");
			System.out.println("7. Salir");
			System.out.println("-----------------------------------");
			// Solicito al usuario que accion quiere realizar con un entero, para que así
			// entre en el switch
			System.out.println("Introduce el número de la acción que quieres realizar");
			respuestaMenu = sc.nextInt();
			// Switch para menu
			switch (respuestaMenu) {
			case 1: {
				System.out.println("Mostrando el estado actual de la sala");
				pintarSala(sala);
				break;
			}
			// Reservar asiento suelto
			case 2: {
				respuestaValida = false;
				System.out.println("Accediendo a reservar asiento suelto...");

				while (!respuestaValida) {
					try {
						System.out.println("Introduce la fila del asiento que quieres reservar");
						filaUsuario = sc.nextInt();
						System.out.println("Introduce la columna del asiento que quieres reservar");
						columnaUsuario = sc.nextInt();
						respuestaValida = true;
						if (reservarAsiento(sala, filaUsuario, columnaUsuario)) {
							System.out.println("¡Asiento reservado! Graciass");
						} else {
							System.out.println("El asiento no está disponible para reservar.");
						}

					} catch (Exception e) {
						System.out.println("Error de formato, introduce NUMERSO por favor");
						sc.nextLine();
					}
				}
				break;
			}
			// Reservar grupo en una fila
			case 3: {
				System.out.println("Accediendo al panel de reservar grupo en una fila");
				// Revisar si lo añado aqui o arriba, pero creo que lo añado aqui para que el
				// try catch sea más sencillo
				int numeroPersonas;
				respuestaValida = false;
				while (!respuestaValida) {
					try {
						System.out.println("Introduce la fila en la que quieres reservar el grupo");
						filaUsuario = sc.nextInt();
						System.out.println("Introduce el número de personas en el grupo");
						numeroPersonas = sc.nextInt();
						respuestaValida = true;
						reservarGrupoEnfila(sala, filaUsuario, numeroPersonas);
					} catch (Exception e) {
						System.out.println("Error de formato, introduce NUMERO por favor");
						sc.nextLine();
					}
				}
				break;
			}
			// Confirmar reservas
			case 4: {
				System.out.println("Accediendo a confirmar reservas...");
				confirmarReservas(sala);
				break;

			}
			// Cancelar reservas
			case 5: {
				System.out.println("Accediendo a cancelar reservas...");
				cancelarReservas(sala);
				break;

			}
			// para invocar al método mostrarEstadisticas
			case 6: {
				System.out.println("Accediendo a mostrar estadisticas...");
				mostrarEstadisticas(sala);

				break;

			}
			// Caso 7 para salir
			case 7: {
				System.out.println("Saliendo del programa...");
				System.out.println("¡Gracias!");
				break;
			}
			// Cierre de parentesis del switch
			}
			// Cierre de parentesis del while respuestaMenu
		}
		// Cierro Scanner
		sc.close();
	}

	/**
	 * Método para pintar el estado actual de la sala de teatro
	 * @param sala. Array 2d de la sala
	 */
	public static void pintarSala(char[][] sala) {
		System.out.println("\t0\t1\t2\t3\t4\t5\t6\t7\t8\t9");
		for (int i = 0; i < sala.length; i++) {
			System.out.print("Fila " + i + ": ");
			for (int j = 0; j < sala[i].length; j++) {

				System.out.print(sala[i][j] + "\t");
			}
			System.out.println();
		}
	}

	/**
	 * Método para comprobar que la posición introducida por el usuario es válida
	 * (dentro de los limites de la sala de teatr)
	 * 
	 * @param sala.    Nuestra sala
	 * @param fila.    Fila de la sala
	 * @param columna. Fila de la columna
	 * @return TRUE si es valida (se inicializa por defecto). FALSE si no es válida
	 */
	public static boolean esPosicionValida(char[][] sala, int fila, int columna) {
		boolean esValida = true;
		// If para comprobar que la posición (fila, columna) está dentro de los límites
		// de la matriz sala.
		if (fila < 0 || fila >= sala.length || columna < 0 || columna >= sala[0].length) {
			esValida = false;
			System.out.println(
					"La posición está fuera de los límites de la sala.");
		}
		return esValida;
	}

	/**
	 * Método para reservar asiento de manera individual
	 * 
	 * @param sala
	 * @param fila
	 * @param columna
	 * @return TRUE si la posición es válida y se ha reservado. FALSE si no está
	 *         disponible
	 */
	public static boolean reservarAsiento(char[][] sala, int fila, int columna) {
		boolean reservado = false;
		if (esPosicionValida(sala, fila, columna)) {
			if (sala[fila][columna] == 'L') {
				sala[fila][columna] = 'R';
				reservado = true;
			} else {
				System.out.println("El asiento no está disponible para reservar, lo siento.");
			}
		}
		return reservado;
	}

	// Crea una función contarEstado con sala, estado de argumentos que
	// devuelva cuántos asientos hay de un estado concreto ('L', 'R' u 'O'). (no
	// imprimir, lo imprimire después)
	public static int contarEstado(char[][] sala, char estado) {
		int contador = 0;
		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j] == estado) {
					contador++;
				}
			}
		}
		return contador;
	}

	/**
	 * @param sala.Sala       de nuestro teatro
	 * @param fila.           fila que quieres reservar
	 * @param numeroPersonas. Personas que son en el grupo que quiere realizar dicha
	 *                        reserva
	 * @return
	 */
	public static int[] reservarGrupoEnfila(char[][] sala, int fila, int numeroPersonas) {
		// Inicializo el resultado con valores que indican que no se encontro un grupo
		// disponible
		int[] resultado = { -1, -1 };
		if (fila < 0 || fila >= sala.length) {
			System.out.println("ERROR. La fila está fuera de los límites de la sala.");
			return resultado;
		}

		for (int j = 0; j <= sala[fila].length - numeroPersonas; j++) {
			boolean grupoDisponible = true;
			for (int k = 0; k < numeroPersonas; k++) {
				if (sala[fila][j + k] != 'L') {
					grupoDisponible = false;
					break;
				}
			}
			if (grupoDisponible) {
				for (int k = 0; k < numeroPersonas; k++) {
					sala[fila][j + k] = 'R';
				}
				resultado[0] = fila;
				resultado[1] = j;
				System.out.println("Grupo de " + numeroPersonas + " personas reservado en la fila " + fila
						+ " a partir del asiento " + j);
				return resultado;
			}
		}

		System.out.println("No se encontró un grupo disponible de " + numeroPersonas + " personas en la fila " + fila);
		return resultado;
	}

	/**
	 * Implementa el método confirmarReservas que recorra la matriz sala y cambie el
	 * estado de todos los asientos reservados ('R') a ocupados ('O'). Después de
	 * confirmar las reservas, muestra un mensaje indicando que todas las reservas
	 * han sido confirmadas.
	 * 
	 * @param sala
	 */
	public static void confirmarReservas(char[][] sala) {
		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j] == 'R') {
					sala[i][j] = 'O';
				}
			}
		}
		System.out.println("Reservas confirmada.");
	}

	/**
	 * Método para cancelar las reservas 
	 * @param sala. Para que pueda cancelar las reservas del parametro de entrada sala
	 */
	public static void cancelarReservas(char[][] sala) {
		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j] == 'R') {
					sala[i][j] = 'L';
				}
			}
		}
		System.out.println("Reservas canceladas.");
	}

	/**
	 * Método tipo void para mostrar las estadisticas del teatro. Numero de asientos
	 * libres, reservados y ocupados. Porcentaje de ocupacion real respecto al total
	 * de asientos y Fila con mas ocupados
	 * 
	 * @param sala
	 */
	public static void mostrarEstadisticas(char[][] sala) {

		int numeroLibres = 0;
		int numeroReservados = 0;
		int numeroOcupados = 0;
		// NUMERO DE DIFERENTES ESTADOS DE LOS ASIENTOS
		// Para recoger e imprimir los asientos libres (L)
		numeroLibres = contarEstado(sala, 'L');
		System.out.println("Número de asientos libres: " + numeroLibres);
		// Para recoger e imprimir los asientos reservados (R)
		numeroReservados = contarEstado(sala, 'R');
		System.out.println("Número de asientos reservados: " + numeroReservados);

		// Para recoger e imprimir los asientos ocupados
		numeroOcupados = contarEstado(sala, 'O');
		System.out.println("Número de asientos ocupados: " + numeroOcupados);

		// Porcentaje de ocupacion respecto al total
		double porcentajeOcupacion = 0;
		int numeroTotalAsientos = 60;
		porcentajeOcupacion = (numeroOcupados / numeroTotalAsientos) * 100.0;
		System.out.println("Porcentaje ocupado actual del teatro: " + porcentajeOcupacion + "%");

		// Fila con mas ocupados
//		int filaMasOcupada;
//		int contadorAsientosOcupados = 0;
//		int []almacenOcupadosPorFila;
//		for (int i = 0; i < sala.length; i++) {
//			for (int j = 0; j < sala[i].length; j++) {
//				if (sala[i][j] == 'O') {
//					contadorAsientosOcupados++;
//					
//				}
//				
//			}
//		}

	}

}
