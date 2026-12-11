public class ArgsOutsideMain {
    public static void main(String[] args) {
        System.out.println(f());
    }

    public static String f() {
        return args[0];
    }
}