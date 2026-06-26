package Listas;

import java.util.ArrayList;
import java.util.List;

public class Names{

	public static void main(String[] args) {

		List<String> list_nombres = new ArrayList<>();

		list_nombres.add("walter");
		list_nombres.add("Manuel");
		list_nombres.add("Sonia");
		list_nombres.add("Andrés");
		list_nombres.add("Pedro");

		// recorrido de la lista de 0 a n-1

		int i = 0;

		for (String n : list_nombres) {
			System.out.println("posición [" + i + "] nombre: " + n);
			i++;
		}
	}

}
