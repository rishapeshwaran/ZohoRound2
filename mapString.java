import java.util.*;

public class mapString {
    public static void main(String[] args) {
        String str1 = "eg";
        String str2 = "ad";
        System.out.println(checkMap(str1, str2) && checkMap(str2, str1));
    }

    public static boolean checkMap(String str1, String str2) {
        HashMap<Character, Character> map = new HashMap<>();
        if (str1.length() != str2.length())
            return false;
        for (int i = 0; i < str1.length(); i++) {
            if (!map.containsKey(str1.charAt(i))) {
                map.put(str1.charAt(i), str2.charAt(i));
            } else {
                if (map.get(str1.charAt(i)) != str2.charAt(i)) {
                    return false;
                }
            }
        }
        return true;
    }
}
