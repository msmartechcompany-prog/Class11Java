/*Write a program performing:

+
-
*
/
%

on two integers.*/
public class Question41 {

    public static void performOperation() {
        int a = 12, b = 13;
        int add, sub, mult, divide, modulus;
        add = a + b;
        sub = b - a;
        mult = a * b;
        divide = a / b;
        modulus = b % a;
        System.out.println(add);
        System.out.println(sub);
        System.out.println(mult);
        System.out.println(divide);
        System.out.println(modulus);

    }
}
