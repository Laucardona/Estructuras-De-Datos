package Arreglos;

public class Arreglo3 {

	public static void main(String[] args) {
		
	double[] notas = {3.5, 4.2, 2.9, 5.0, 4.8};
        double mayor = notas[0];
        double menor = notas[0];

    for (int i = 0; i < notas.length; i++) {
    if (notas[i] > mayor) {
                mayor = notas[i];
            }

    if (notas[i] < menor) {
                menor = notas[i];
            }
        }

    System.out.println("Nota mayor: " + mayor);
    System.out.println("Nota menor: " + menor);

	}

}
