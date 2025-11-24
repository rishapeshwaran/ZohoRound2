class StrStr {
    public static void main(String[] args) {
        String s1 = "GeeksForGeeks1";
        String s2 = "Geek1";
        int n1 = s1.length();
        int n2 = s2.length();
        int index = -1;
        int l = 0;
        for (int i = 0; i <= n1 - n2; i++) {
            // if (s1.substring(i, i + n2).equals(s2)) {
            // index = i;
            // System.out.println("S2 is substring of s2 at " + index);
            // break;
            // }
            if (s1.charAt(i) == s2.charAt(0)) {
                int k = i;
                for (int j = 0; j < n2; j++) {
                    if (s1.charAt(k++) == s2.charAt(j)) {
                        l = 1;
                    } else {
                        l = 0;
                        break;
                    }
                }
            }
            if (l == 1) {
                System.out.println("S2 is substring of s1 " + i);
            }
        }
    }
}