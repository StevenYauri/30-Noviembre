package tarea;

public class NumeroMayor {
    public static void main(String[] args) {

        int[] numeros = {25, 60, 95, 40, 80};

        int mayor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        System.out.println("El número mayor es: " + mayor);
    }
}