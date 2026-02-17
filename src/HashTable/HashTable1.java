package HashTable;

import java.util.Hashtable;

public class HashTable1 {

	public static void main(String[] args) {
		
		Hashtable<String, String> usuarios = new Hashtable<>();

     usuarios.put("admin", "1234");
    usuarios.put("laura", "abcd");
     usuarios.put("carlos", "5678");

        String claveIngresada = "laura";
        
        

 if (usuarios.containsKey(claveIngresada)) {
	 
          System.out.println("Usuario encontrado");
          System.out.println("Contraseña: " + usuarios.get(claveIngresada));
          
          
        } else {
        	
          System.out.println("Usuario no existe");
          
          
        }
	}

}
