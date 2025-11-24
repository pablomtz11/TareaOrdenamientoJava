import java.util.Arrays;

public class BurbujaCadena {

    public static void main(String[] args) {
        char[] letras = {'z', 'a', 'p', 'e', 'l', 'o', 'b'};

        System.out.println("Arreglo original: " + Arrays.toString(letras));


        bubbleSort(letras);

        System.out.println("Arreglo ordenado alfabéticamente: " + Arrays.toString(letras));
    }

    public static void bubbleSort(char[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    char temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
