import java.util.ArrayList;

public class miss_repeat {
    public static void main(String[] args) {
        int arr[] = { 3, 2, 4 };
        ArrayList<Integer> list = new ArrayList<>();
        int arr1[] = new int[arr.length];
        for (int i : arr) {
            if (arr1[i] == 1) {
                list.add(i);
            }
            arr1[arr[i] - 1] = 1;
        }
        // for (int i = 1; i < arr1.length; i++) {
        // if (arr1[i] == 0) {
        // list.add(i);
        // break;
        // }
        // }
        System.out.println(list);
    }
}
