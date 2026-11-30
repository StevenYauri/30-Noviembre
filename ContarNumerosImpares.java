package tarea;

public class ContarNumerosImpares {
    public static void main(String[] args) {

        int[] numeros = {10, 15, 22, 37, 40, 51, 64, 73, 88, 90};

        int cantidadImpares = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 != 0) {
                cantidadImpares++;
            }
        }

        System.out.println("Cantidad de números impares: " + cantidadImpares);
    }
}