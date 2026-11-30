package tarea;

public class NumeroMenor {
    public static void main(String[] args) {

        int[] numeros = {25, 12, 4, 18, 30};

        int menor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.println("El número menor es: " + menor);
    }
}