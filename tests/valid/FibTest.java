public class FibTest {
    public static void main(String[] args) {
        System.out.println(fib(5));
        System.out.println(fib(10));
        System.out.println(fib(5 + 10));
    }

    public static int fib(int n) {
        if (n > 0) {
            if (n <= 2) {
                return 1;
            } else {
                return fib(n - 1) + fib(n - 2);
            }
        } else {
            return 0;
        }
    }
}