package Listas2;

import java.util.ArrayList;
import java.util.List;

public class Listas {
	
	public static void main(String[] args) {
		
		List<String> list_nombres = new ArrayList<>();
		
		list_nombres.add("walter");
		list_nombres.add("Manuel");
		list_nombres.add("Sonia");
		list_nombres.add("Andrés");
		list_nombres.add("Pedro");
		
	System.out.println("Lista inicial:" + list_nombres);
	System.out.println("Tamaño inicial:" + list_nombres.size());
	
	list_nombres.remove(1);
	System.out.println("\nDespues de eliminar la posición 1:");
	System.out.println("Lista: " + list_nombres);
	System.out.println("Tamaño: " + list_nombres.size());
	
	list_nombres.add("Laura");
	System.out.println("\nDespués de agregar a 'Laura': " );
	System.out.println("Lista: " + list_nombres);
	System.out.println("Tamaño: " + list_nombres.size());

		
	}

}
