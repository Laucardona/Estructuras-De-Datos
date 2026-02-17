package ArrayList;

import java.util.ArrayList;

public class ArrayList3 {

	public static void main(String[] args) {

        ArrayList<Double> precios = new ArrayList<>();

        precios.add(1500.0);
        precios.add(2300.0);
        precios.add(1200.0);
        precios.add(3000.0);

        double total = 0;

        for (int i = 0; i < precios.size(); i++) {
            total = total + precios.get(i);
        }

        System.out.println("Total a pagar: " + total);

        if (total > 5000) {
            System.out.println("Aplica descuento");
        } else {
            System.out.println("No aplica descuento");
        }

	}

}
