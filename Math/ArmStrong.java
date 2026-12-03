public class ArmStrong {

    public static boolean isArmStrong(int n) {
        int original = n;
        int sum = 0;

        while(n > 0) {
            int digit = n % 10;

            int res = digit * digit * digit;
            sum += res;

            n = n / 10;
        }

        return sum == original;
    }

    public static void main(String[] args) {
        boolean result = isArmStrong(153);
        System.out.println(result);
    }
}
