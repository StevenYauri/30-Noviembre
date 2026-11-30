package tarea;

import java.util.Scanner;

public class PosicionNumero {
    public static void main(String[] args) {

        int[] numeros = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 110, 120, 130, 140, 150};

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int buscar = entrada.nextInt();

        int posicion = -1;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscar) {
                posicion = i + 1; // posición para el usuario
                break;
            }
        }

        if (posicion != -1) {
            System.out.println("El número se encuentra en la posición " + posicion);
        } else {
            System.out.println("Número no encontrado");
        }

        entrada.close();
    }
}