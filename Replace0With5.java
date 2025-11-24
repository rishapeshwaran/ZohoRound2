public class Replace0With5 {
    public static void main(String[] args) {
        int ans = 0;
        int num = 1004;
        int temp = 0;
        while (num > 0) {
            int d = num % 10;
            if (d == 0) {
                d = 5;
            }
            ans = ans * 10 + d;
            num /= 10;
        }
        num = 0;
        while (ans > 0) {
            num = num * 10 + (ans % 10);
            ans = ans / 10;
        }
        System.out.println(num);
    }
}
