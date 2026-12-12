
import java.util.Arrays;

public class MetodoDeBurbuja {
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean intercambiado;

        System.out.println("Arreglo inicial: " + Arrays.toString(arr));
        System.out.println("-----------------------");

        for (int i = 0; i < n - 1; i++) {
            intercambiado = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    intercambiado = true;
                }
            }
            System.out.println("pasada" + (i + 1) + ":" + Arrays.toString(arr));

            if (!intercambiado) {
                System.out.println("El arreglo ya esta ordenado");
                break;
            }
        }    

        
    }

    public static void main(String[] args) {
        int[] numeros = { 2, 1, 3, 4, 5, };
        bubbleSort(numeros);
        System.out.println("----------------------");
        System.out.println("resultado final: ");
        for (int num : numeros) {
            System.out.print(num + " ");
        }
    }
}
