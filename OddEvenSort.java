import java.util.*;

public class OddEvenSort {
    public static void main(String[] args) {
        int arr[] = { 13, 2, 4, 15, 12, 10, 5 };
        System.out.println(Arrays.toString(arr));
        for (int i = 0; i < arr.length; i += 2) {
            int min = i;
            for (int j = i; j < arr.length; j += 2) {
                if (arr[min] > arr[j]) {
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
        for (int i = 1; i < arr.length; i += 2) {
            int max = i;
            for (int j = i; j < arr.length; j += 2) {
                if (arr[max] < arr[j]) {
                    max = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[max];
            arr[max] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}
