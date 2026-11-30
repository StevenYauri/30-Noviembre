package tarea;

public class ArregloAlReves {
    public static void main(String[] args) {

        int[] numeros = {10, 20, 30, 40, 50, 60, 70, 80};

        int contador = 1;

        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.println(contador + " " + numeros[i]);
            contador++;
        }
    }
}
