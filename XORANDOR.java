public class XORANDOR {
    public static void main(String[] args) {
        String s = "1C0C1C1A0B1";
        int ans = Integer.parseInt(s.charAt(0) + "");
        int st = 1;
        while (st < s.length() - 1) {
            if (s.charAt(st) == 'A') {
                ans &= Integer.parseInt(s.charAt(st + 1) + "");
            } else if (s.charAt(st) == 'B') {
                ans |= Integer.parseInt(s.charAt(st + 1) + "");
            } else {
                // System.out.println(s.charAt(st + 1));
                ans ^= Integer.parseInt(s.charAt(st + 1) + "");
            }
            st += 2;
        }
        System.out.println(ans);
    }
}
