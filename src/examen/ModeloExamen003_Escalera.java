package examen;

import java.util.Random;
import java.util.Scanner;

public class ModeloExamen003_Escalera {
	
	/* =========================================================================
	 * BLOQUE 1: VARIABLES GLOBALES (ESTADO DEL JUEGO)
	 * Declaramos las variables como 'static' para que todos los métodos 
	 * (main, seleccionaJuego, etc.) puedan acceder a ellas directamente.
	 * ========================================================================= */
	
	/* PATRÓN MATRIZ BIDIMENSIONAL COMO DICCIONARIO:
	 * Cada fila es un "juego". Columna 0 = Palabra Inicio, Columna 1 = Palabra Objetivo. */
	static String[][] juegos = { { "CASA", "PATO" }, { "PISO", "TUBO" }, { "CENA", "MURO" }, { "BONO", "DEDO" },
			{ "ROJO", "PASA" } };
	static String palabraInicio;
	static String palabraObjetivo;
	// Almacenará el historial completo de la partida en forma de String
	static String jugada;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		/* =========================================================================
		 * BLOQUE 2: BANDERAS Y CONTADORES
		 * Variables vitales para controlar los bucles 'while' sin usar 'break'.
		 * ========================================================================= */
		// Es jugada válida cuando solo cambia una letra entre la palabraDelJugador y la
		// anterior jugada (o palabra inicial si es la primera jugada)
		boolean jugadaValida = false;
		boolean hayGanador = false;
		int intentosRestantes = 7;

		String jugadaActual;
		
		System.out.println("Bienvenido al juego de la Escalera de Palabras");
		System.out.println("Seleccionando palabras de juego de forma automática...");
		
		// Inicializamos el estado del juego llamando a un método externo
		seleccionaJuego();
		
		System.out.println("Palabra de inicio: " + palabraInicio);
		System.out.println("Palabra objetivo: " + palabraObjetivo);
		System.out.println("------------------------------");
		
		/* =========================================================================
		 * BLOQUE 3: BUCLE PRINCIPAL DEL JUEGO (GAME LOOP)
		 * El juego continúa MIENTRAS no haya ganador Y queden intentos.
		 * ========================================================================= */
		while (!hayGanador && intentosRestantes > 0) {
			
			/* =========================================================================
			 * BLOQUE 4: VALIDACIÓN DE LA ENTRADA DEL USUARIO
			 * Este bucle atrapa al usuario hasta que meta una palabra que cumpla las 
			 * normas (4 letras y solo cambie 1). NO resta intentos si se equivoca de norma.
			 * ========================================================================= */
			while (!jugadaValida) {
				System.out.println("Introduce una palabra:");
				
				// PATRÓN NORMALIZACIÓN: Pasamos a mayúsculas directamente al leer
				// para evitar problemas si el usuario escribe en minúsculas.
				jugadaActual = sc.nextLine().toUpperCase();
				
				// 1ª Comprobación: Filtro de longitud
				if (jugadaActual.length() != 4) {
					System.out.println("Error, la longitud de la palabra es incorrecta (4 letras)");
				} else {
					// 2ª Comprobación: Lógica del juego (solo 1 letra cambiada)
					if (compruebaIntento(jugadaActual)) {
						System.out.println("Palabra recogida correctamente");
						
						// Actualizamos el historial concatenando la nueva palabra
						jugada += jugadaActual + " - ";
						intentosRestantes--; // Solo restamos intento si la jugada fue 100% válida
						jugadaValida = true; // Permite salir del bucle de validación
					} else {
						System.out.println("ERROR. Has cambiado más de 1 letra");
					}
				}
			} // Fin bucle validación (!jugadaValida)
			
			// Mostramos la información de la jugada
			System.out.println("El último intento fue: " + ultimoIntento());
			
			// PATRÓN RESETEO DE BANDERA INTERIOR: 
			// Vital para que en el próximo turno el usuario vuelva a entrar al bucle de validación.
			jugadaValida = false;
			
			System.out.println("Jugada: " + jugada);
			System.out.println("Intentos restantes: " + intentosRestantes);

			/* =========================================================================
			 * BLOQUE 5: COMPROBACIONES DE FIN DE PARTIDA
			 * ========================================================================= */
			
			/* PATRÓN VICTORIA PRIMERO: 
			 * Siempre evaluamos si ha ganado ANTES de evaluar si ha perdido. 
			 * Así, si acierta en su último intento (0 restantes), le dará la victoria
			 * y no le dirá que ha perdido a la vez. */
			if (ultimoIntento().equals(palabraObjetivo)) {
				hayGanador = true; // Romperá el bucle principal
				System.out.println("¡¡ENHORABUENA!!");
				System.out.println("HAS ALCANZADO LA PALABRA");
			}
			
			// Evaluación de derrota (solo si no le quedan intentos y encima no ha ganado)
			if (intentosRestantes == 0 && !hayGanador) {
				System.out.println("Has agotado todos tus intentos...");
				System.out.println("¡¡¡¡YOU LOSE!!!!");
			}
		} // Fin bucle principal (!hayGanador && intentosRestantes > 0)
		
		System.out.println("Saliendo del programa...");
		sc.close();
	}

	/* =========================================================================
	 * MÉTODOS AUXILIARES
	 * ========================================================================= */

	public static void seleccionaJuego() {
		Random rd = new Random();
		int casillaAleatoria;
		
		// PATRÓN SELECCIÓN DINÁMICA: Usamos .length para que funcione aunque 
		// la matriz cambie de tamaño en el futuro.
		casillaAleatoria = rd.nextInt(juegos.length);
		
		// Accedemos a las columnas fijas (0 y 1) de la fila aleatoria
		palabraInicio = juegos[casillaAleatoria][0];
		palabraObjetivo = juegos[casillaAleatoria][1];
		jugada = palabraInicio + " - ";
	}

	public static String ultimoIntento() {
		String ultimaJugada = "";
		
		/* PATRÓN BLINDAJE DE STRINGS (TRY-CATCH):
		 * Extraer subcadenas con matemáticas fijas (-7, -3) es peligroso. 
		 * Si por algún motivo la cadena es muy corta, substring() explotaría. 
		 * El try-catch lo evita y asigna un valor de rescate. */
		try {
			ultimaJugada = ultimaJugada + jugada.substring(jugada.length() - 7, jugada.length() - 3);
		} catch (Exception e) {
			System.out.println("Aviso del Sistema: NO hay historial suficiente para extraer el intento");
			ultimaJugada = palabraInicio;
		}
		return ultimaJugada;
	}

	public static boolean compruebaIntento(String intento) {
		boolean esCorrecto = false;
		int contadorIguales = 0;
		
		// Arrays para almacenar cada letra por separado
		char[] intentoDespiezado;
		char[] ultimoIntentoDespiezado;
		
		// Normalizo todo a mayusculas por seguridad
		intento = intento.toUpperCase();
		
		/* PATRÓN DESPIECE DE STRING:
		 * toCharArray() es la herramienta perfecta para convertir una palabra 
		 * en un array y poder comparar sus letras una a una en un bucle for. */
		intentoDespiezado = intento.toCharArray();
		ultimoIntentoDespiezado = ultimoIntento().toCharArray();

		// Recorremos las letras (sabemos que ambas tienen 4 letras gracias a la validación en el main)
		for (int i = 0; i < intentoDespiezado.length; i++) {
			// Comparamos la letra de la posición 'i' de ambas palabras
			if (intentoDespiezado[i] == ultimoIntentoDespiezado[i]) {
				contadorIguales++;
			}
		}
		
		/* LÓGICA CORE DEL JUEGO:
		 * Si exactamente 3 letras son iguales, significa que EXACTAMENTE 1 es diferente.
		 * Por tanto, cumple las normas de la "Escalera de palabras". */
		if (contadorIguales == 3) {
			esCorrecto = true;
		}
		return esCorrecto;
	}

}