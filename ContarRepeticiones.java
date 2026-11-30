package tarea;

import java.util.Scanner;

public class ContarRepeticiones {
    public static void main(String[] args) {

        int[] numeros = {8, 5, 8, 3, 8, 10, 8, 7, 2, 4};

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int buscar = entrada.nextInt();

        int contador = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscar) {
                contador++;
            }
        }

        System.out.println("El número " + buscar + " aparece " + contador + " veces.");

        entrada.close();
    }
}