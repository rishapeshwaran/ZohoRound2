import java.lang.reflect.Array;
import java.util.Arrays;

public class gapsum {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        int gap = 5;
        int sumarr[] = new int[gap];
        for (int i = 0; i < gap; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j += gap) {
                sum += arr[j];
            }
            sumarr[i] = sum;
        }
        System.out.println(Arrays.toString(sumarr));
    }
}
