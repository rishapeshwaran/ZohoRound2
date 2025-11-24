import java.util.Arrays;

public class MultiplyPoly {
    public static void main(String[] args) {
        int A[] = { 5, 0, 10, 6 };
        int B[] = { 1, 2, 4 };
        int res[] = new int[A.length + B.length - 1];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < B.length; j++) {
                res[i + j] += A[i] * B[j];
            }
        }
        System.out.println(Arrays.toString(res));
    }
}
