public class LateInit {
    public static void main(String[] args) {
        int c;
        int i = 0;
        c = 0;
        while (i < 5) {
            if (i % 2 == 0) {
                c = c + i;
            } else {
                if (i > 3) c = c - 1;
            }
            i = i + 1;
        }
        System.out.println(c);
    }
}