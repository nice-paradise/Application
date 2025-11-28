public class Application {

    public static void main(String[] args) {
        one();
        System.out.println("Hello");
    }

    public static void  one() {
        int a = 14;
        int b = 15;
        System.out.printf("one: a=%d, b=%d%n", a, b);

        two();

        b = 1000;
        System.out.println("two: a + b = " + (a + b));
    }

    public static void  two() {
        int c = 10;
        int d = 30;
        System.out.printf("one: a=%d, b=%d%n", c, d);

        three();

        c = 100;
        System.out.println("two: c + d = " + (c + d));
    }

    public static void  three() {
        int e = 5;
        int f = 2;
        System.out.printf("one: a=%d, b=%d%n", e, f);
    }
}
