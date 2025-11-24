public class Numeric_Sum {
    public static void main(String[] args) {
        String s = "1abc23a";
        int num = 0;
        int sum = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                num = (num * 10) + Integer.parseInt(c + "");
            } else {
                sum += num;
                num = 0;
            }
        }
        sum += num;
        System.out.println(sum);
    }
}
