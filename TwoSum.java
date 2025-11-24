import java.util.*;

public class TwoSum {
    public static void main(String[] args) {
        int arr[] = { 1, 4, 45, 6, 10, 8 };
        int X = 46;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (map.containsKey(X - arr[i])) {
                System.out.println("(" + map.get(X - arr[i]) + "," + i + ")");
                break;
            } else {
                map.put(arr[i], i);
            }
        }
    }
}
