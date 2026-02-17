package ArrayList;

import java.util.ArrayList;

public class ArrayList1 {

	public static void main(String[] args) {
		 ArrayList<String> frutas = new ArrayList<>();

	        frutas.add("Manzana");
	        frutas.add("Banano");
	        frutas.add("Mango");
	        frutas.add("Pera");

	        frutas.remove("Mango");

	        for (int i = 0; i < frutas.size(); i++) {
	            System.out.println(frutas.get(i));
	        }

	        System.out.println("Cantidad final: " + frutas.size());
	}

}
