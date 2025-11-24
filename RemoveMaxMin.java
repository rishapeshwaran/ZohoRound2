import java.util.*;

public class RemoveMaxMin {
    public static void main(String[] args) {
        int arr[] = { -2, 8, 7, 1, -5 };
        List<Integer> list = new ArrayList<>();
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        for (int i = 1; i < arr.length - 1; i++) {
            list.add(arr[i]);
        }
        System.out.println(list);
    }
}
