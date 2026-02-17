package HashTable;

import java.util.Hashtable;

public class HashTable2 {

	public static void main(String[] args) {
		
		 Hashtable<String, Integer> ventas = new Hashtable<>();

	      ventas.put("Enero", 100);
	       ventas.put("Febrero", 200);
	       ventas.put("Marzo", 150);

	   int total = 0;

	        
	    for (String mes : ventas.keySet()) {
	            total = total + ventas.get(mes);
	        }

	System.out.println("Total vendido: " + total);

	}

}
