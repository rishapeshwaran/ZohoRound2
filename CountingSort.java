import java.util.Arrays;

class CountingSort {
    public static void main(String[] args) {
        String s = "geeksforgeeks";
        int arr[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'a']++;
        }
        System.out.println(Arrays.toString(arr));
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0)
                System.out.print(((char) ('a' + i) + "").repeat(arr[i]));
        }
    }
}