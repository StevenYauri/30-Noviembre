package tarea;

public class CopiarArreglo {
    public static void main(String[] args) {

        int[] original = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        int[] copia = new int[original.length];

        // Copiar elementos
        for (int i = 0; i < original.length; i++) {
            copia[i] = original[i];
        }

        System.out.println("Arreglo original:");
        for (int i = 0; i < original.length; i++) {
            System.out.print(original[i] + " ");
        }

        System.out.println("\n");

        System.out.println("Arreglo copiado:");
        for (int i = 0; i < copia.length; i++) {
            System.out.print(copia[i] + " ");
        }
    }
}
