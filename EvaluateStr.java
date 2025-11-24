public class EvaluateStr {
    public static void main(String[] args) {
        String s = "67542-/+-";
        int firstOp = 0;
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                firstOp = i;
                break;
            }
        }
        int ans = Integer.parseInt(s.charAt(0) + "");
        int last = firstOp;
        for (int i = 1; i < last; i++) {
            if (s.charAt(firstOp) == '+') {
                ans += Integer.parseInt(s.charAt(i) + "");
            } else if (s.charAt(firstOp) == '-') {
                ans -= Integer.parseInt(s.charAt(i) + "");
            } else if (s.charAt(firstOp) == '*') {
                ans *= Integer.parseInt(s.charAt(i) + "");
            } else if (s.charAt(firstOp) == '/') {
                ans /= Integer.parseInt(s.charAt(i) + "");
            }
            firstOp++;
        }
        System.out.println(ans);
    }
}
