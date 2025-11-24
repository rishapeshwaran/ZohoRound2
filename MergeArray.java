import java.util.ArrayList;
import java.util.List;

public class MergeArray {
    public static void main(String[] args) {
        int arr1[] = { 1, 2, 3, 4, 5 };
        int arr2[] = { 10 };
        List<Integer> list = new ArrayList<>();
        int j = 0, i = 0;
        while (i < arr1.length || j < arr2.length) {
            int val;
            if (i < arr1.length && j < arr2.length) {
                if (arr1[i] < arr2[j]) {
                    val = arr1[i];
                    i++;
                } else if (arr2[j] < arr1[i]) {
                    val = arr2[j];
                    j++;
                } else {
                    val = arr1[i];
                    i++;
                    j++;
                }
            } else if (!(i < arr1.length)) {
                val = arr2[j];
                j++;
            } else {
                val = arr1[i];
                i++;
            }
            if (list.isEmpty()) {
                list.add(val);
            } else if (val != list.get(list.size() - 1)) {
                list.add(val);
            }
        }
        System.out.println(list);
    }
}
