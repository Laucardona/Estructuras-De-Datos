package HashMap;

import java.util.HashMap;

public class HashMap1 {

	public static void main(String[] args) {
		
		HashMap<Integer, String> personas = new HashMap<>();

        personas.put(1, "Ana");
        personas.put(2, "Luis");
        personas.put(3, "Carlos");

        for (int i = 1; i <= personas.size(); i++) {
            System.out.println("ID: " + i + " Nombre: " + personas.get(i));
        }
	}

}
