package HashMap;

import java.util.HashMap;

public class HashMap3 {

	public static void main(String[] args) {
		

        HashMap<Integer, Double> notas = new HashMap<>();

        notas.put(1, 4.0);
        notas.put(2, 2.5);
        notas.put(3, 3.8);

        for (int i = 1; i <= notas.size(); i++) {

            if (notas.get(i) >= 3.0) {
                System.out.println("Nota " + i + " aprobada");
            } else {
                System.out.println("Nota " + i + " reprobada");
            }
        }
	}

}
