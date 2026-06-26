package Calcularnotas;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.println("calcular promedio");
		System.out.println("Por favor, use coma para los decimales: ejemplo: 4,3");
		double n1, n2, n3, n4; // Son las notas de entrada 
		double promedio; // La nota de salida que es el promedio 
		
		System.out.println("ingrese la primera nota:");
		n1=entrada.nextDouble();
		
		System.out.println("ingrese la segunda nota:");
		n2=entrada.nextDouble();
		
		System.out.println("ingrese la tercera nota:");
		n3=entrada.nextDouble();
		
		System.out.println("ingrese la cuarta nota:");
		n4=entrada.nextDouble();
		promedio = (n1+n2+n3+n4)/4;
		
		System.out.println("El promedio de su nota es:" + promedio);
		
		if (promedio >= 3.0){
		System.out.println("¡felicitaciones! usted aprobó la materia");
		} else {
		System.out.println("Lo siento, usted no aprobó la materia");
		}
				
				
	}

}
