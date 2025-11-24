public class FindCode {
    public static void main(String[] args) {
        int n = 5, sum = 12;
        String s = "";

        while (sum > 0) {
            if (sum > 9) {
                s += "9";
                sum -= 9;
            } else {
                s += "" + sum;
                sum = 0;
                break;
            }
        }
        s += ("0").repeat(n - s.length());
        System.out.println(s);
    }
}
