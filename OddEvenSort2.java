import java.util.Arrays;

public class OddEvenSort2 {
    public static void main(String[] args) {
        int arr[] = { 19, 5, 21, 1, 19 };
        int n = arr.length;
        int left = 0, right = arr.length - 1;
        while (left < right) {
            while (left < right && arr[left] % 2 != 0) {
                left++;
            }
            while (left < right && arr[right] % 2 == 0) {
                right--;
            }
            if (right > left) {
                int temp = arr[right];
                arr[right] = arr[left];
                arr[left] = temp;
            }
            System.out.println(left + "-" + right);
        }

        for (int i = 0; i < left; i++) {
            int min = i;
            for (int j = i; j < left; j++) {
                if (arr[min] < arr[j]) {
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
        for (int i = left; i < arr.length; i++) {
            int max = i;
            for (int j = i; j < arr.length; j++) {
                if (arr[max] > arr[j]) {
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