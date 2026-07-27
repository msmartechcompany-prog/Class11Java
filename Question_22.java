// Swap two integer variables without using a third variable.

public class Question_22 {

    public static void swappingInteger() {
        int a = 3, b = 2;
        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println(a);
        System.out.println(b);

    }
}
