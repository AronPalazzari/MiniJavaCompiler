public class ReturnWrongType {
    public static void main(String[] args) {
        System.out.println(f());
    }

    public static int f() {
        return true;
    }
}