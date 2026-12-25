package video2;

/**
 * Suma todos los números que hay entre otros dos, los dos incluidos.
 */
public class Sumador2 {

	/**
	 * Este método suma todos los números que hay en un intervalo
	 * 
	 * @param numero1 Inicio del intervalo
	 * @param numero2 Fin del intervalo
	 * @return suma de todos los números que hay en el intervalo definido
	 */
	public static int sumar(int numero1, int numero2) {
		int suma = 0;
		for (int i = numero1; i <= numero2; i++) {
			suma += i;
		}
		return suma;
	}

	public static void main(String[] args) {
		int numero1 = Integer.parseInt(args[0]);
		int numero2 = Integer.parseInt(args[1]);
		System.out.println("Sumo desde " + numero1 + " hasta " + numero2 + ": ");
		System.out.println(sumar(numero1, numero2));
	}
}
