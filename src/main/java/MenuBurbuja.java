import java.util.Scanner;

public class MenuBurbuja {

    public static void ordenarNumeros(Scanner sc) {
        System.out.print("Cantidad de números: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }


        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int aux = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = aux;
                }
            }
        }

        System.out.println("Ordenados:");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }

    public static boolean mayorQue(char[] a, char[] b) {
        int min = Math.min(a.length, b.length);
        for (int i = 0; i < min; i++) {
            if (a[i] > b[i]) return true;
            if (a[i] < b[i]) return false;
        }
        return a.length > b.length;
    }

    public static void ordenarCadenas(Scanner sc) {
        System.out.print("Cantidad de cadenas: ");
        int n = sc.nextInt();
        sc.nextLine();

        char[][] arr = new char[n][];

        for (int i = 0; i < n; i++) {
            System.out.print("Cadena " + (i + 1) + ": ");
            arr[i] = sc.nextLine().toCharArray();
        }


        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (mayorQue(arr[j], arr[j + 1])) {
                    char[] aux = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = aux;
                }
            }
        }

        System.out.println("Cadenas ordenadas:");
        for (char[] c : arr) System.out.println(String.valueOf(c));
    }


    }

