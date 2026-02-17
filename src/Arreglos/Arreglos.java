package Arreglos;

public class Arreglos {

	public static void main(String[] args) {
		int[] numeros = new int[6];

       numeros[0] = 5;
        numeros[1] = 10;
       numeros[2] = 15;
        numeros[3] = 20;
        numeros[4] = 25;
       numeros[5] = 30;

      int suma = 0;

   for (int i = 0; i < numeros.length; i++) {
            suma = suma + numeros[i];
            System.out.println("Número en posición " + i + ": " + numeros[i]);
        }

  System.out.println("La suma total es: " + suma);
    }

	}


