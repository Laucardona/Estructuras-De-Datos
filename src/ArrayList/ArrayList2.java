package ArrayList;

import java.util.ArrayList;

public class ArrayList2 {

	public static void main(String[] args) {
		ArrayList<Integer> edades = new ArrayList<>();

        edades.add(18);
        edades.add(25);
        edades.add(30);
        edades.add(16);
        edades.add(40);

        int mayores = 0;

        for (int i = 0; i < edades.size(); i++) {
            if (edades.get(i) >= 18) {
                mayores++;
            }
        }

        System.out.println("Personas mayores de edad: " + mayores);
	}

}
