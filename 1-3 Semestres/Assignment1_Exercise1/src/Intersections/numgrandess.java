package Intersections;

public class numgrandess {
    public static void main(String[] args) {
        
        int[] numeros = {3,5,8,10,1,6,24,45,11,9};
        
        int mayor = numeros[0];
        int mayor2 = 0;
        
        System.out.print("Los numeros son: ");
        
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
            
            if (numeros[i] > mayor) {
                mayor2 = mayor;
                mayor = numeros[i];
             }
        }
        
        System.out.println();
        System.out.println("El numero mayor es: " + mayor);
        System.out.println("El segundo numero mayor es: " + mayor2);
    }
}