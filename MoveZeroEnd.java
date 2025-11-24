import java.util.Arrays;

public record MoveZeroEnd() {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 0, 4, 3, 0, 5, 0 };
        int ptr = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[ptr++] = arr[i];
            }
        }
        for (int i = ptr; i < arr.length; i++) {
            arr[i] = 0;
        }
        System.out.println(Arrays.toString(arr));
    }
}
