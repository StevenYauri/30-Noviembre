package tarea;

public class ContarPositivosNegativos {
    public static void main(String[] args) {

        int[] numeros = {10, -5, 20, -8, 15, 30, -12, 25, 40, 18};

        int positivos = 0;
        int negativos = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > 0) {
                positivos++;
            } else if (numeros[i] < 0) {
                negativos++;
            }
        }

        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
    }
}
