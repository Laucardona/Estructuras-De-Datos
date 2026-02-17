package HashMap;

import java.util.HashMap;

public class HashMap2 {

	public static void main(String[] args) {
		
		 HashMap<Integer, Integer> numeros = new HashMap<>();

	        numeros.put(1, 10);
	        numeros.put(2, 20);
	        numeros.put(3, 30);

	        int suma = 0;

	        for (int i = 1; i <= numeros.size(); i++) {
	            suma = suma + numeros.get(i);
	        }

	        System.out.println("Suma total: " + suma);
	}

}
