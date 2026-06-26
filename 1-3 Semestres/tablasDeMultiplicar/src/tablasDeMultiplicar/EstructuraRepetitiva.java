package tablasDeMultiplicar;

public class EstructuraRepetitiva {

	public static void main(String[] args) {
		int numero = 8;
		System.out.println("TABLA DE MULTIPLICAR DEL NUMERO:" + numero + "*****");

		/*
		 * System.out.println(numero +"* 1 ="+ 3*1); System.out.println(numero +"* 2 ="+
		 * 3*2); System.out.println(numero +"* 3 ="+ 3*3); System.out.println(numero
		 * +"* 4 ="+ 3*4); System.out.println(numero +"* 5 ="+ 3*5);
		 * System.out.println(numero +"* 6 ="+ 3*6); System.out.println(numero +"* 7 ="+
		 * 3*7); System.out.println(numero +"* 8 ="+ 3*8); System.out.println(numero
		 * +"* 9 ="+ 3*9);
		 */
	
			for (int i= 0; i <= 100; i +=2) {
			System.out.println(numero + " * " + i + " =" + 3 * i);

		}

	}
}
