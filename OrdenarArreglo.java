package tarea;

public class OrdenarArreglo {
    public static void main(String[] args) {

        int[] numeros = {25, 10, 30, 5, 20, 12, 3};

        // Ordenamiento de menor a mayor
        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = i + 1; j < numeros.length; j++) {
                if (numeros[i] > numeros[j]) {
                    int aux = numeros[i];
                    numeros[i] = numeros[j];
                    numeros[j] = aux;
                }
            }
        }

        System.out.println("Números ordenados de menor a mayor:");

        for (int i = 0; i < numeros.length; i++) {
            System.out.println((i + 1) + " " + numeros[i]);
        }
    }
}