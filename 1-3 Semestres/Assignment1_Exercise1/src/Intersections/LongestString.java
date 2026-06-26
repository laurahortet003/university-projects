package Intersections;

import java.util.Scanner;

public class LongestString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Preguntar por la cantidad de palabras a ingresar
        System.out.print("Ingrese el tamaño del arreglo: ");
        int size = scanner.nextInt();
        scanner.nextLine();

        // Verificar si el tamaño es mayor a 0
        if (size <= 0) {
            System.out.println("El tamaño del arreglo debe ser mayor a 0.");
            scanner.close();
            return;
        }

        // Crear el array para ingresar las palabras
        String[] array = new String[size];

        // Solicitar por consola cada una de las cadenas y añadirlas al array
        for (int i = 0; i < size; i++) {
            System.out.print("Ingrese el String[" + i + "]: ");
            array[i] = scanner.nextLine();
        }

        // Encontrar la cadena más larga
        int longestIndex = 0;

        //Recorrer cada una de las cadenas y asignar el index cada vez que la siguiente sea mas
        //larga a la cadena que está asignada como la más grande.
        for (int i = 1; i < array.length; i++) {
            if (array[i].length() > array[longestIndex].length()) {
                longestIndex = i;
            }
        }

        // Imprimir el resultado en consola
        System.out.println("\n--- Resultado ---");
        System.out.println("Índice del String más largo : " + longestIndex);
        System.out.println("String más largo            : \"" + array[longestIndex] + "\"");

        scanner.close();
    }
}