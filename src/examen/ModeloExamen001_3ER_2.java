package examen;

import java.util.Random;
import java.util.Scanner;

public class ModeloExamen001_3ER_2 {
	
	/* =========================================================================
	 * BLOQUE 1: CONSTANTES Y VARIABLES GLOBALES
	 * ========================================================================= */
	/* PATRÓN DE CONSTANTES CONFIGURABLES:
	 * Al definir las fichas aquí arriba, si mañana te piden que el juego 
	 * sea de '@' contra '#', solo cambias dos líneas de código y todo funciona. */
	static char FICHA_USUARIO = 'X';
	static char FICHA_CPU = 'O';
	static char CASILLA_VACIA = '-';
	static char[][] tablero = new char[3][3];
	static Random rd = new Random();

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// Banderas de estado de la partida
		boolean esEmpate;
		int contadorFichas = 0;
		boolean hayGanador;
		int filaUsuario;
		int columnaUsuario;
		boolean movimientoValido = false;
		String respuesta;

		/* PATRÓN DE TURNOS (MÁQUINA DE ESTADOS): 
		 * Usamos un entero (1 o 0) o un boolean para ir alternando de quién es el turno. */
		int monedaTurnos;
		
		/* =========================================================================
		 * BLOQUE 2: BUCLE EXTERNO (REINICIO DE PARTIDA)
		 * ========================================================================= */
		do {
			/* PATRÓN DE RESETEO VITAL: 
			 * Limpiamos todas las banderas y contadores ANTES de empezar el bucle 
			 * del juego para que no arrastre la victoria/derrota de la partida anterior. */
			contadorFichas = 0;
			esEmpate = false;
			hayGanador = false;
			
			System.out.println("--------------------------------------------------");
			System.out.println("--------BIENVENIDO AL JUEGO DEL 3 EN RAYA---------");
			System.out.println("--------------------------------------------------");
			System.out.println();
			
			System.out.println("Preparando el tablero...");
			limpiarTablero(); // PATRÓN DE INICIALIZACIÓN: Llenar el array de '-'
			
			System.out.println("Tirando moneda para decidir quien comienza...");
			monedaTurnos = jugadorInicial();
			
			/* =========================================================================
			 * BLOQUE 3: BUCLE PRINCIPAL DEL JUEGO
			 * Condición: Se juega MIENTRAS no haya ganador Y no haya empate.
			 * ========================================================================= */
			while (!hayGanador && !esEmpate) {
				
				// ---------------- TURNO DEL USUARIO ----------------
				if (monedaTurnos == 1) {
					// Reseteo el boolean para atrapar al usuario en su validación
					movimientoValido = false;
					System.out.println("Turno del usuario");
					
					/* =========================================================================
					 * BLOQUE 4: VALIDACIÓN BLINDADA DE COORDENADAS
					 * ========================================================================= */
					while (!movimientoValido) {
						try {
							System.out.println("Introduce la fila donde quieres colocar ficha...");
							filaUsuario = sc.nextInt();
							System.out.println("Introduce la columna donde quieres colocar ficha...");
							columnaUsuario = sc.nextInt();
							
							/* PATRÓN DE CONDICIÓN COMPUESTA (Límites + Casilla Vacía):
							 * Primero miramos que no se salga (>= 0 y < 3). Si eso se cumple, 
							 * llamamos a usuarioMueveFicha para ver si la casilla es '-'. */
							if (filaUsuario >= 0 && filaUsuario < 3 && columnaUsuario >= 0 && columnaUsuario < 3
									&& usuarioMueveFicha(filaUsuario, columnaUsuario)) {
								System.out.println("Usuario coloca ficha correctamente");
								movimientoValido = true; // Rompe el bucle de validación
								imprimeTablero();
							} else {
								System.out.println("Error, introduce una casilla válida");
							}
						} catch (Exception e) {
							/* PATRÓN TRY-CATCH: 
							 * Protege el nextInt() contra letras. Se limpia el buffer obligatoriamente. */
							System.out.println("ERROR: ¡Debes introducir números enteros!");
							sc.nextLine();
						}
					} // Fin validación usuario
					
					contadorFichas++;
					
					// Comprobación de si USUARIO es ganador al final de su turno
					hayGanador = esGanador(FICHA_USUARIO);
					if (!hayGanador) {
						// PATRÓN CAMBIO DE TURNO: Le pasamos la pelota a la CPU
						monedaTurnos = 0;
					}
					
				// ---------------- TURNO DE LA CPU ----------------
				} else {
					System.out.println("Turno de la CPU");
					
					// La CPU tiene su propia lógica encapsulada para buscar huecos
					mueveFichaAleatoria();
					imprimeTablero();
					contadorFichas++;

					// Comprobación de si la CPU ha ganado al final de su turno
					hayGanador = esGanador(FICHA_CPU);
					if (!hayGanador) {
						// PATRÓN CAMBIO DE TURNO: Le pasamos la pelota al USUARIO
						monedaTurnos = 1;
					}
				}
				
				/* =========================================================================
				 * LÓGICA DE EMPATE
				 * ========================================================================= */
				// Si el tablero está lleno (9 fichas) y nadie ha puesto hayGanador a true
				if (contadorFichas == 9) {
					esEmpate = true; // Esto romperá el bucle principal
				}
			} // Fin del bucle de partida (!hayGanador && !esEmpate)
			
			/* =========================================================================
			 * BLOQUE 5: RESOLUCIÓN DE LA PARTIDA Y REINICIO
			 * ========================================================================= */
			if (hayGanador && monedaTurnos == 1) {
				System.out.println("¡¡Ha ganado el usuario!!");
			} else if (hayGanador && monedaTurnos == 0) {
				System.out.println("¡¡Ha ganado la CPU!!");
			} else {
				if (contadorFichas == 9) {
					System.out.println("-----------¡Empate!----------");
					System.out.println("Ningún jugador hizo 3 en raya");
				}
			}
			
			// PATRÓN LIMPIEZA DE BUFFER: Tras leer números, preparamos la lectura de String
			sc.nextLine();
			System.out.println("¿Quieres jugar otra partida? (S/N)");
			respuesta = sc.nextLine();
			
		} while (respuesta.equalsIgnoreCase("S"));
		
		System.out.println("Gracias por haber jugado al 3 EN RAYA");
		System.out.println("¡ADIOS!");
		sc.close();
	}

	/* =========================================================================
	 * MÉTODOS AUXILIARES
	 * ========================================================================= */

	/**
	 * Función para imprimir el tablero (Recorrido estándar de matriz 2D)
	 */
	public static void imprimeTablero() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(tablero[i][j] + "\t");
			}
			System.out.println();
		}
	}

	/**
	 * Función para limpiar tablero, poniendo todas las casillas a CASILLA_VACIA (-)
	 */
	public static void limpiarTablero() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				tablero[i][j] = CASILLA_VACIA;
			}
		}
	}

	/**
	 * @return numero entero. 1 --> Comienza Jugador. 0 --> Comienza CPU
	 */
	public static int jugadorInicial() {
		int numeroAleatorio;
		numeroAleatorio = rd.nextInt(2); // Genera 0 o 1
		return numeroAleatorio;
	}

	/**
	 * PATRÓN BÚSQUEDA ALEATORIA CON FILTRO:
	 * La CPU genera números al azar MIENTRAS caigan en casillas ocupadas.
	 */
	public static void mueveFichaAleatoria() {
		int filaAleatoria;
		int columnaAleatoria;
		boolean estaOcupada = true;
		
		// Lógica para repetir si está ocupada la casilla
		while (estaOcupada) {
			// Generar posicion aleatoria (la longitud del tablero es 3x3)
			filaAleatoria = rd.nextInt(tablero.length);
			columnaAleatoria = rd.nextInt(tablero[0].length);

			if (tablero[filaAleatoria][columnaAleatoria] == CASILLA_VACIA) {
				// Asigno la ficha de la cpu y rompo el bucle
				tablero[filaAleatoria][columnaAleatoria] = FICHA_CPU;
				System.out.println("CPU coloca ficha correctamente");
				estaOcupada = false;
			} else {
				System.out.println("La CPU intentó colocar su ficha en una casilla ocupada");
				System.out.println("Repitiendo movimiento...");
				estaOcupada = true; // Sigue atrapada en el while
			}
		}
	}

	/**
	 * Método para que el usuario coloque ficha
	 * @return booleano donde true = se coloca ficha y false = posición no válida (ocupada)
	 */
	public static boolean usuarioMueveFicha(int filaUsuario, int columnaUsuario) {
		boolean posicionValida = false;

		// Solo la coloca si está vacía
		if (tablero[filaUsuario][columnaUsuario] == CASILLA_VACIA) {
			tablero[filaUsuario][columnaUsuario] = FICHA_USUARIO;
			posicionValida = true;
		}

		return posicionValida;
	}

	/**
	 * PATRÓN EVALUACIÓN DE VICTORIAS:
	 * Recorre filas y columnas buscando 3 letras iguales.
	 * Utiliza '&& !hayGanador' en los bucles for para ser EFICIENTE y parar de buscar
	 * en cuanto detecta que alguien ha ganado (prohibido usar 'break').
	 */
	public static boolean esGanador(char ficha) {
		boolean hayGanador = false;
		
		// Comprobación de casillas verticalmente (columnas)
		for (int i = 0; i < tablero.length && !hayGanador; i++) {
			if (tablero[0][i] == ficha && tablero[1][i] == ficha && tablero[2][i] == ficha) {
				hayGanador = true;
			}
		}
		
		// Comprobación de casillas horizontalmente (filas)
		for (int j = 0; j < tablero.length && !hayGanador; j++) {
			if (tablero[j][0] == ficha && tablero[j][1] == ficha && tablero[j][2] == ficha) {
				hayGanador = true;
			}
		}
		
		if (!hayGanador) {
			// Comprobación de casillas en diagonal 1 y 2
			if (tablero[0][0] == ficha && tablero[1][1] == ficha && tablero[2][2] == ficha) {
				hayGanador = true;
			} else if (tablero[0][2] == ficha && tablero[1][1] == ficha && tablero[2][0] == ficha) {
				hayGanador = true;
			}
		}
		
		return hayGanador;
	}

}