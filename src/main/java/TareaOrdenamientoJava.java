import java.util.Arrays;
import java.util.Scanner;

public class TareaOrdenamientoJava {
    public static void main(String[] args) {
        int[] arreglo = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Arreglo original: " + Arrays.toString(arreglo));

        burbuja(arreglo);

        System.out.println("Arreglo ordenado: " + Arrays.toString(arreglo));
    }


    public static void burbuja(int[] arreglo) {
        int n = arreglo.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]) {

                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }
    }
}
