package tarea;

public class PromedioNotas {
    public static void main(String[] args) {

        int[] notas = {15, 18, 17, 14, 16};

        int suma = 0;
        double promedio;

        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }

        promedio = (double) suma / notas.length;

        System.out.println("Suma de notas: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}