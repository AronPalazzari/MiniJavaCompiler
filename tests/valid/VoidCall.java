public class VoidCall {
    public static void main(String[] args) {
        hello(1);
        eins();
    }

    public static void hello(int n) {
        System.out.println(n);
        return;
    }

    public static int eins() {
        return 1;
    }
}