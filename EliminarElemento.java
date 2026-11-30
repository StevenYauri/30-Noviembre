package tarea;

import java.util.Scanner;

public class EliminarElemento {
    public static void main(String[] args) {

        int[] numeros = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};

        Scanner entrada = new Scanner(System.in);

        System.out.println("Antes:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        System.out.print("\n\nIngrese el número a eliminar: ");
        int eliminar = entrada.nextInt();

        System.out.println("\nDespués:");
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] != eliminar) {
                System.out.print(numeros[i] + " ");
            }
        }

        entrada.close();
    }
}