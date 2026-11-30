package tarea;

import java.util.Scanner;

public class BuscarNumero {
    public static void main(String[] args) {

        int[] numeros = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int buscar = entrada.nextInt();

        boolean encontrado = false;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscar) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            System.out.println("Número encontrado");
        } else {
            System.out.println("Número no encontrado");
        }

        entrada.close();
    }
}