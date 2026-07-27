/*Compare two numbers using relational operators.

Print:

* Greater than
* Less than
* Equal*/
public class Question45 {

    public static void relationalOperator() {
        int num1 = 13, num2 = 12;
        if (num1 > num2) {
            System.out.println(num1 + " is greater than " + num2);

        } else if (num1 < num2) {
            System.out.println(num2 + " is less than " + num1);

        } else {
            System.out.println(num1 + " is equal to " + num2);
        }
    }
}
