package tarea;

public class SegundoNumeroMayor {
    public static void main(String[] args) {

        int[] numeros = {45, 90, 32, 85, 70, 60, 25};

        int mayor = numeros[0];
        int segundoMayor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {

            if (numeros[i] > mayor) {
                segundoMayor = mayor;
                mayor = numeros[i];
            } else if (numeros[i] > segundoMayor && numeros[i] != mayor) {
                segundoMayor = numeros[i];
            }
        }

        System.out.println("Mayor: " + mayor);
        System.out.println("Segundo mayor: " + segundoMayor);
    }
}
