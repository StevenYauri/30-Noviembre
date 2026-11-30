package tarea;

public class ContarNumerosPares {
    public static void main(String[] args) {

        int[] numeros = {10, 15, 22, 37, 40, 51, 64, 73, 88, 90};

        int cantidadPares = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                cantidadPares++;
            }
        }

        System.out.println("Cantidad de números pares: " + cantidadPares);
    }
}