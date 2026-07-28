/*### 48.

Demonstrate compound assignment operators.

+=
-=
*=
/=
%=

---


---*/
public class Question48 {

    public static void assignmentOperator() {
        int num1 = 2;
        int num2 = 3;
        int num3 = 4;
        int num4 = 16;
        int num5 = 7;
        num1 += 2;
        num2 -= 3;
        num3 *= 2;
        num4 /= 4;
        num5 %= 3;
        System.out.println("Add of the first number is:" + num1);
        System.out.println("subtract of the second number  is:" + num2);
        System.out.println("Multiply of the third number is:" + num3);
        System.out.println("Divide  of the fourth number is:" + num4);
        System.out.println("Modulus of the fifth number is:" + num5);

    }
}
