/*### 49.

Write a calculator that accepts two numbers and prints the results of all arithmetic operations.

---*/
 /*import java.util.Scanner;

public class Question49 {

    public static void calculator() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first number:");
        double num1 = input.nextDouble();
        System.out.println("Enter the Second number:");
        double num2 = input.nextDouble();
        System.out.println("Choose the operator(+,-,*,/,%):");
        String Operator = input.next();
        double add, sub, mult, divide, mod;
        switch (Operator) {

            case "+":
                add = num1 + num2;
                System.out.println("Add of two number is:" + add);
                break;
            case "-":
                sub = num1 - num2;
                System.out.println("Sub of two number is:" + sub);
                break;
            case "*":
                mult = num1 * num2;
                System.out.println("Multiply of two number is:" + mult);
                break;
            case "/":
                divide = num1 / num2;
                System.out.println("Division of two number is:" + divide);
                break;

            case "%":
                mod = num1 % num2;
                System.out.println("Modulus of the number is:" + mod);
                break;

            default:
                System.out.println("Error!");

        }
        input.close();

    }
}*/

public class Question49 {

    public static void calculator() {
        double num1 = 4;
        double num2 = 2;
        double add, sub, mult, div, mod;
        add = num1 + num2;
        sub = num1 - num2;
        mult = num1 * num2;
        div = num1 / num2;
        mod = num1 % num2;
        System.out.println("Add of two number is:" + add);
        System.out.println("subtract of two number is:" + sub);
        System.out.println("Product of two number is:" + mult);
        System.out.println("Division of two number is:" + div);
        System.out.println("modulus of the number is:" + mod);

    }
}
