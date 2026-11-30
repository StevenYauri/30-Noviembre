package tarea;

public class CompararArreglos {
    public static void main(String[] args) {

        int[] arreglo1 = {10, 20, 30, 40, 50};
        int[] arreglo2 = {10, 20, 30, 40, 50};

        boolean iguales = true;

        for (int i = 0; i < arreglo1.length; i++) {
            if (arreglo1[i] != arreglo2[i]) {
                iguales = false;
                break;
            }
        }

        if (iguales) {
            System.out.println("Los arreglos son iguales.");
        } else {
            System.out.println("Los arreglos son diferentes.");
        }
    }
}