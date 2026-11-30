package tarea;

public class UnirArreglos {
    public static void main(String[] args) {

        int[] arreglo1 = {5, 10, 15, 20, 25};
        int[] arreglo2 = {30, 35, 40, 45, 50};

        int[] arreglo3 = new int[arreglo1.length + arreglo2.length];

        // Copiar elementos del primer arreglo
        for (int i = 0; i < arreglo1.length; i++) {
            arreglo3[i] = arreglo1[i];
        }

        // Copiar elementos del segundo arreglo
        for (int i = 0; i < arreglo2.length; i++) {
            arreglo3[arreglo1.length + i] = arreglo2[i];
        }

        System.out.println("Arreglo unido:");

        for (int i = 0; i < arreglo3.length; i++) {
            System.out.print(arreglo3[i] + " ");
        }
    }
}