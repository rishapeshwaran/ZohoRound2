public class sqrt {
    public static void main(String[] args) {
        int n = 26;
        int mid;
        int st = 1;
        int end = n;
        int ans = 0;
        while (st <= end) {
            mid = (st + (end - st) / 2);
            if (mid * mid == n) {
                ans = mid;
                break;
            } else if ((mid * mid) <= n) {
                st = mid + 1;
                ans = mid;
            } else {
                end = mid - 1;
            }
        }
        System.out.println(ans);
    }
}
