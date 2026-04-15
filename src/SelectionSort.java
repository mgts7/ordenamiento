import java.util.Arrays;

public class SelectionSort {
    public static <T extends Comparable<T>>
    void selectionSort(T[] arr) {
        int totalIter = 0;
        for (int i = 0; i < arr.length; i++) {
            int indiceMinino = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j].compareTo(arr[indiceMinino]) > 0) {
                    indiceMinino = j;
                }
                totalIter++;
            }
            if (indiceMinino != i) {
                T aux = arr[i];
                arr[i] = arr[indiceMinino];
                arr[indiceMinino] = aux;
            }
        }
        System.out.println("Total Itera: " + totalIter);
    }
}