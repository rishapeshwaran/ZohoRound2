public class gcd {
    public static void main(String[] args) {
        int n1 = 72, n2 = 6;
        while (n1 % n2 != 0) {
            int temp = n1 % n2;
            n1 = n2;
            n2 = temp;
        }
        System.out.println(n2);
    }
}
