public class WrongArgType {
    public static void main(String[] args) {
        System.out.println(f(true));
    }

    public static int f(int n) {
        return n;
    }
}